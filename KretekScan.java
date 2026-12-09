import java.net.*;
import java.io.*;
import java.util.*;

public class KretekScan {
    static {
        System.loadLibrary("engine");
    }
    private native boolean checkPortNative(String ip, int port);

    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.out.println("Usage: java KretekScan <URL>");
            return;
        }

        KretekScan scanner = new KretekScan();
        String targetUrl = args[0];
        
        boolean isOpen = scanner.checkPortNative("104.16.0.1", 443);
        System.out.print("{\"c_port_443_open\": " + isOpen + ",");

        URL url = new URL(targetUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
        conn.setConnectTimeout(10000);
        conn.setInstanceFollowRedirects(true);

        int status = conn.getResponseCode();
        
        System.out.print(" \"target\": \"" + targetUrl + "\",");
        System.out.print(" \"status_code\": " + status + ",");
        System.out.print(" \"final_url\": \"" + conn.getURL().toString() + "\",");
        
        // Headers
        System.out.print(" \"headers\": {");
        Map<String, List<String>> headerFields = conn.getHeaderFields();
        int hCount = 0;
        for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
            if (entry.getKey() != null) {
                String key = entry.getKey().replace("\"", "\\\"");
                String val = String.join(", ", entry.getValue()).replace("\"", "\\\"");
                System.out.print("   \"" + key + "\": \"" + val + "\"");
                hCount++;
                if (hCount < headerFields.size() - 1) {
                    System.out.print(",");
                }
            }
        }
        System.out.print(" },");
        
        // Body Snippet (FIX: Ganti println jadi print)
        System.out.print(" \"body_snippet\": \"");
        try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
            String inputLine;
            int count = 0;
            while ((inputLine = in.readLine()) != null && count < 10) {
                String safeLine = inputLine.replace("\\", "\\\\").replace("\"", "\\\"").trim();
                System.out.print(safeLine + "\\n"); // Pake print, bukan println
                count++;
            }
        } catch (Exception e) {}
        System.out.print("\"");
        System.out.println("}");
    }
}
