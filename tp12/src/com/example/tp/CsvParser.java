package com.example.tp;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class CsvParser {

	public static List<Record> readCsv(String path) throws IOException {
		try (Stream<String> lines = Files.lines(Paths.get(path))) {
			return lines.skip(1) // ignorer l'entête
					.map(l -> l.split(",")).map(t -> new Record(Integer.parseInt(t[0]), t[1], Double.parseDouble(t[2])))
					.collect(Collectors.toList());
		}
	}

	public static void writeCsv(List<Record> records, String path) throws IOException {
		try (BufferedWriter bw = Files.newBufferedWriter(Paths.get(path))) {
			bw.write("id,name,score");
			bw.newLine();
			for (Record r : records) {
				bw.write(r.getId() + "," + r.getName() + "," + r.getScore());
				bw.newLine();
			}
		}
	}
}
