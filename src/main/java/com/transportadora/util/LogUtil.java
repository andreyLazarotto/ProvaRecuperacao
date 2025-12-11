package com.transportadora.util;
import com.transportadora.util.LogUtil;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogUtil {

    private static final String LOG_FILE = "logs_frete.txt";

    public static void gravarLog(String tipoFrete, double distancia, double valorFinal) throws IOException {
        String logMessage = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) +
                " - " + tipoFrete + " - " + distancia + " - " + valorFinal;

        // garante que o arquivo existe
        if (!Files.exists(Paths.get(LOG_FILE))) {
            Files.createFile(Paths.get(LOG_FILE));
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            writer.write(logMessage);
            writer.newLine();
        }
    }
}