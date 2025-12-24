package com.example.tp;

import java.io.IOException;
import java.nio.file.*;

public class FileUtils {

    public static void copy(String src, String dest) throws IOException {
        Files.copy(Paths.get(src), Paths.get(dest),
                   StandardCopyOption.REPLACE_EXISTING);
    }

    public static void delete(String path) throws IOException {
        Files.deleteIfExists(Paths.get(path));
    }
}
