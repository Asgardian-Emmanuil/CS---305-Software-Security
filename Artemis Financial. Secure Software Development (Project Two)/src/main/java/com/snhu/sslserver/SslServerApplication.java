package com.snhu.sslserver;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
 * Main Spring Boot application class.
 * Starts the secure server application.
 */
@SpringBootApplication
public class SslServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SslServerApplication.class, args);
    }
}

/*
 * REST controller responsible for generating
 * and returning a SHA-256 checksum.
 */
@RestController
class ServerController {

    /*
     * Generates a checksum for a unique string
     * and returns it through a secure HTTPS endpoint.
     */
    @RequestMapping("/hash")
    public String myHash() throws NoSuchAlgorithmException {

        // Unique data string required for the assignment
        String data = "Emmanuil Kosariev";

        // Create MessageDigest object using SHA-256
        MessageDigest digest = MessageDigest.getInstance("SHA-256");

        // Generate the hash value using UTF-8 encoding
        byte[] hash = digest.digest(
                data.getBytes(StandardCharsets.UTF_8));

        // Convert byte array to hexadecimal string
        String checksum = bytesToHex(hash);

        // Return information to the web browser
        return "<h2>Checksum Verification</h2>"
                + "<p><b>Data:</b> " + data + "</p>"
                + "<p><b>Algorithm:</b> SHA-256</p>"
                + "<p><b>Checksum:</b> " + checksum + "</p>";
    }

    /*
     * Converts the generated hash bytes
     * into a hexadecimal string representation.
     */
    private static String bytesToHex(byte[] hash) {

        StringBuilder hexString = new StringBuilder();

        // Process each byte in the hash
        for (byte b : hash) {

            String hex =
                    Integer.toHexString(0xff & b);

            // Add leading zero if needed
            if (hex.length() == 1) {
                hexString.append('0');
            }

            hexString.append(hex);
        }

        return hexString.toString();
    }
}