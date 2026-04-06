package com.productivitytracker.tracker.service;

import org.springframework.stereotype.Service;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class AIService {

    public String classify(String title) {

        try {
            URL url = new URL("http://localhost:11434/api/generate");

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String prompt = "Classify into one word: productive, distraction, or neutral. "
                    + title.replace("\n", " ").replace("\"", "");

            String safePrompt = prompt.replace("\"", "\\\"");

            String body = "{"
                    + "\"model\":\"phi3\","
                    + "\"prompt\":\"" + safePrompt + "\","
                    + "\"stream\": false"
                    + "}";

            OutputStream os = conn.getOutputStream();
            os.write(body.getBytes("utf-8"));
            os.flush();

            // 🔥 IMPORTANT: check response code
            int status = conn.getResponseCode();

            InputStream is = (status == 200) ?
                    conn.getInputStream() :
                    conn.getErrorStream();

            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            StringBuilder response = new StringBuilder();

            String line;
            while ((line = br.readLine()) != null) {
                response.append(line);
            }

            String res = response.toString().toLowerCase();

            System.out.println("OLLAMA RAW RESPONSE: " + res); // 👈 debug

            if (res.contains("productive")) return "productive";
            if (res.contains("distraction")) return "distraction";
            if (res.contains("neutral")) return "neutral";

            return "neutral";

        } catch (Exception e) {
            e.printStackTrace();
            return "neutral";
        }
    }
}