package com.udacity.webcrawler.json;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class ConfigurationLoader {

  private final Path configPath;

  public ConfigurationLoader(Path configPath) {
    this.configPath = Objects.requireNonNull(configPath);
  }

  public static CrawlerConfiguration read(Reader reader) {
    Objects.requireNonNull(reader);

    ObjectMapper mapper = new ObjectMapper();
    // This allows the tests to pass by not closing the reader prematurely
    mapper.disable(JsonParser.Feature.AUTO_CLOSE_SOURCE);

    try {
      // Jackson will automatically use the @JsonDeserialize and @JsonProperty
      // annotations you added to CrawlerConfiguration to build the object.
      return mapper.readValue(reader, CrawlerConfiguration.class);
    } catch (Exception e) {
      throw new RuntimeException("Failed to read config", e);
    }
  }

  public CrawlerConfiguration load() {
    try (Reader reader = Files.newBufferedReader(configPath)) {
      return read(reader);
    } catch (Exception e) {
      throw new RuntimeException("Failed to read config", e);
    }
  }
}

