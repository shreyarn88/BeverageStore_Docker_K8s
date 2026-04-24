package de.uniba.dsg.jaxrs.db;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * A utility class for handling custom files.
 */
public class CustomFileHandler {

    // Singleton instance of CustomFileHandler
    private static CustomFileHandler instance = null;

    // The base path for file operations
    private final String basePath = "/mnt/data/";

    /**
     * Private constructor to enforce singleton pattern.
     */
    private CustomFileHandler() {
        // Empty private constructor to prevent external instantiation
    }

    /**
     * Writes data to a file with the specified file name.
     *
     * @param fileName the name of the file
     * @param data     the data to be written
     * @throws IOException if an I/O error occurs
     */
    public synchronized void writeToFile(String fileName, String data) throws IOException {
        Path filePath = Path.of(basePath, (fileName + ".json"));
        Files.writeString(filePath, data);
    }

    /**
     * Reads data from a file with the specified file name.
     *
     * @param fileName the name of the file
     * @return the content of the file as a string
     * @throws IOException if an I/O error occurs
     */
    public synchronized String readFromFile(String fileName) throws IOException {
        Path filePath = Path.of(basePath, (fileName + ".json"));
        return Files.readString(filePath);
    }

    /**
     * Deletes a file with the specified file name.
     *
     * @param fileName the name of the file to be deleted
     * @return true if the file is successfully deleted, false otherwise
     * @throws IOException if an I/O error occurs
     */
    public synchronized boolean deleteFile(String fileName) throws IOException {
        Path filePath = Path.of(basePath, (fileName + ".json"));
        return Files.deleteIfExists(filePath);
    }

    /**
     * Reads all files that start with the specified file name in the base path.
     *
     * @param fileName the prefix of the file names to be read
     * @return a list of file contents as strings
     * @throws IOException if an I/O error occurs
     */
    public synchronized List<String> readAllFromFile(String fileName) throws IOException {
        try (Stream<Path> paths = Files.walk(Paths.get(basePath))) {
            return paths.filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().startsWith(fileName))
                    .map(this::convertPathToString)
                    .collect(Collectors.toList());
        }
    }

    /**
     * Converts a file path to its corresponding string content.
     *
     * @param path the file path to be converted
     * @return the content of the file as a string
     */
    private String convertPathToString(Path path) {
        try {
            return Files.readString(path);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Returns the singleton instance of CustomFileHandler.
     *
     * @return the CustomFileHandler instance
     */
    public static CustomFileHandler getInstance() {
        if (instance == null) {
            instance = new CustomFileHandler();
        }
        return instance;
    }
}
