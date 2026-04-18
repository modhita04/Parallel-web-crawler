package com.udacity.webcrawler.main;

import com.google.inject.Guice;
import com.google.inject.Module;
import com.udacity.webcrawler.WebCrawler;
import com.udacity.webcrawler.WebCrawlerModule;
import com.udacity.webcrawler.json.ConfigurationLoader;
import com.udacity.webcrawler.json.CrawlResult;
import com.udacity.webcrawler.json.CrawlResultWriter;
import com.udacity.webcrawler.json.CrawlerConfiguration;
import com.udacity.webcrawler.profiler.Profiler;
import com.udacity.webcrawler.profiler.ProfilerModule;
import java.io.OutputStreamWriter;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import javax.inject.Inject;

public final class WebCrawlerMain {
  private final CrawlerConfiguration config;
  @Inject
  private WebCrawler crawler;
  @Inject
  private Profiler profiler;

  private WebCrawlerMain(CrawlerConfiguration config) {
    this.config = (CrawlerConfiguration)Objects.requireNonNull(config);
  }

  private void run() throws Exception {
    Guice.createInjector(new Module[]{new WebCrawlerModule(this.config), new ProfilerModule()}).injectMembers(this);
    CrawlResult result = this.crawler.crawl(this.config.getStartPages());
    CrawlResultWriter resultWriter = new CrawlResultWriter(result);
    if (!this.config.getResultPath().isEmpty()) {
      Path resultPath = Paths.get(this.config.getResultPath());
      resultWriter.write(resultPath);
    } else {
      OutputStreamWriter writer = new OutputStreamWriter(System.out);
      resultWriter.write(writer);
      writer.flush();
    }

    if (!this.config.getProfileOutputPath().isEmpty()) {
      Path profilePath = Paths.get(this.config.getProfileOutputPath());
      this.profiler.writeData(profilePath);
    } else {
      this.profiler.writeData(new OutputStreamWriter(System.out));
    }

  }

  public static void main(String[] args) throws Exception {
    if (args.length != 1) {
      System.out.println("Usage: WebCrawlerMain [starting-url]");
    } else {
      CrawlerConfiguration config = (new ConfigurationLoader(Path.of(args[0]))).load();
      (new WebCrawlerMain(config)).run();
    }
  }
}
