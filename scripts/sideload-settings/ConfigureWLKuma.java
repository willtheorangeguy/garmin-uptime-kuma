import com.garmin.connectiq.common.appsettings.json.Setting;
import com.garmin.connectiq.common.appsettings.json.SettingsManager;
import com.garmin.monkeybrains.serialization.Serializer;

import java.io.Console;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

class ConfigureWLKuma {
    static String validateUrl(String input) {
        String url = input.strip();
        try {
            URI uri = URI.create(url);
            int port = uri.getPort();
            if (url.length() <= 512 && url.startsWith("https://")
                    && uri.getHost() != null && !uri.getRawAuthority().endsWith(":")
                    && (port == -1 || (port >= 1 && port <= 65535))
                    && uri.getRawUserInfo() == null && uri.getRawQuery() == null
                    && uri.getRawFragment() == null
                    && uri.getRawPath().matches("[A-Za-z0-9\\-._~!$&'()+,;=:@/]*")
                    && !uri.getRawPath().matches(".*(?:^|/)\\.{1,2}(?:/|$).*")) {
                return url;
            }
        } catch (IllegalArgumentException ignored) {
            // URI errors can contain the user's input.
        }
        throw new IllegalArgumentException("Enter an HTTPS server URL with no username, query, or fragment.");
    }

    static byte[] settings(Path descriptor, String url, String instance, char[] token) throws Exception {
        url = validateUrl(url);
        if (instance.length() > 72 || instance.chars().anyMatch(Character::isISOControl)) {
            throw new IllegalArgumentException("Instance name must be 72 characters or fewer.");
        }
        String value = new String(token);
        if (!value.matches("[A-Za-z0-9._~+/=\\-]{1,4096}")) {
            throw new IllegalArgumentException("The token is empty or has an invalid character.");
        }
        Map<Object, Object> properties = new LinkedHashMap<>();
        try (var input = Files.newInputStream(descriptor)) {
            for (var entry : new SettingsManager(input).getSettings()) {
                if (entry instanceof Setting setting) {
                    properties.put(setting.getKey(), setting.getDefaultValue());
                }
            }
        }
        if (!(properties.get("baseUrl") instanceof String)
                || !(properties.get("instanceName") instanceof String)
                || !(properties.get("token") instanceof String)) {
            throw new IOException("This file is not a compatible WristLab Kuma settings descriptor.");
        }
        properties.put("baseUrl", url);
        properties.put("instanceName", instance);
        properties.put("token", value);
        Console c = System.console();
        if(c != null) {
            int m = Integer.parseInt(c.readLine("Refresh minutes (0,5,15,30,60): "));
            if(!java.util.Set.of(0,5,15,30,60).contains(m)) throw new IllegalArgumentException("Invalid interval");
            properties.put("minutes", m);
            if(properties.containsKey("manage")) properties.put("manage","yes".equalsIgnoreCase(c.readLine("Enable controls (yes/no): ")));
            if(properties.containsKey("online")) properties.put("online","yes".equalsIgnoreCase(c.readLine("Online aircraft lookup (yes/no): ")));
            if(properties.containsKey("hide")) properties.put("hide","yes".equalsIgnoreCase(c.readLine("Hide stopped guests (yes/no): ")));
        }
        return Serializer.serialize(properties);
    }

    public static void main(String[] args) {
        if (args.length != 2 || System.console() == null) {
            System.err.println("Launch the helper in an interactive console.");
            System.exit(1);
        }
        Path descriptor = Path.of(args[0]);
        Path output = Path.of(args[1]);
        if (Files.exists(output)) {
            System.err.println("WLKuma.SET already exists. Move it out of this folder before creating a new one.");
            System.exit(1);
        }

        Console console = System.console();
        String url = console.readLine("WristLab Kuma HTTPS URL: ");
        if (url == null) { return; }
        try {
            url = validateUrl(url);
        } catch (IllegalArgumentException err) {
            System.err.println(err.getMessage());
            System.exit(1);
        }
        String instance = console.readLine("Instance name (optional): ");
        if (instance == null) { return; }
        char[] token = console.readPassword("Paste your WristLab Kuma token (hidden): ");
        if (token == null) { return; }

        byte[] data = null;
        int result = 0;
        try {
            data = settings(descriptor, url, instance, token);
            Files.write(output, data, StandardOpenOption.CREATE_NEW);
            console.printf("Created %s%n", output);
            console.printf("Copy it to GARMIN/APPS/SETTINGS on the watch. Treat it like the token.%n");
        } catch (IllegalArgumentException err) {
            System.err.println(err.getMessage());
            result = 1;
        } catch (Exception err) {
            System.err.println("Could not write the settings file (" + err.getClass().getSimpleName() + ").");
            result = 1;
        } finally {
            Arrays.fill(token, (char)0);
            if (data != null) { Arrays.fill(data, (byte)0); }
        }
        if (result != 0) { System.exit(result); }
    }
}
