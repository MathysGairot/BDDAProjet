package BDDA;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class DBConfig {
    public String dbpath;
    
    public DBConfig(String chemin) {
        dbpath = chemin;
    }
    
    public static DBConfig LoadDBConfig(File fichier_config) throws IOException {
        if (fichier_config == null || !fichier_config.exists()) {
            throw new IOException("Fichier de configuration introuvable : " + fichier_config);
        }

        String dbpath = null;

        try (BufferedReader reader = new BufferedReader(new FileReader(fichier_config))) {
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String value = parts[1].trim();

                    if (key.equals("dbpath")) {
                        if (value.endsWith("/DB’")) {
                            dbpath = value;
                        } else {
                            throw new IllegalArgumentException("Champ 'dbpath' manquant dans le fichier de configuration (/DB)'");
                        }
                       
                    }
                }
            }
        }

        if (dbpath == null) {
            throw new IllegalArgumentException("Champ 'dbpath' manquant dans le fichier de configuration.");
        }

        return new DBConfig(dbpath);
    }
    
    
}