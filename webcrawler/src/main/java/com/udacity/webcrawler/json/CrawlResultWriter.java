package com.udacity.webcrawler.json;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;

public final class CrawlResultWriter {
  private final CrawlResult result;

  public CrawlResultWriter(CrawlResult result) {
    this.result = Objects.requireNonNull(result);
  }

  public void write(Path path) {
    Objects.requireNonNull(path);
    // Use TRUNCATE_EXISTING to ensure the file contains only the most recent crawl result.
    // If the file exists, it will be overwritten; if not, it will be created.
    try (Writer writer = Files.newBufferedWriter(path,
            StandardOpenOption.CREATE,
            StandardOpenOption.TRUNCATE_EXISTING)) {
      this.write(writer);
    } catch (IOException e) {
      throw new RuntimeException("Failed to write result to " + path, e);
    }
  }

  public void write(Writer writer) {
    Objects.requireNonNull(writer);
    ObjectMapper mapper = new ObjectMapper();
    // This prevents the mapper from closing the writer, allowing the caller
    // (like the Main class) to decide when to finish.
    mapper.disable(JsonGenerator.Feature.AUTO_CLOSE_TARGET);

    try {
      mapper.writeValue(writer, this.result);
    } catch (IOException e) {
      throw new RuntimeException("Failed to write result", e);
    }
  }
}