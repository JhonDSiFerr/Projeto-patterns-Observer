package org.example;


public class NewsChannel extends Subject {

    private String latestNews;

    public void publishNews(String news) {
        this.latestNews = news;
        System.out.println("[CANAL] Nova notícia publicada: " + news);
        notifyObservers(news);
    }

    public String getLatestNews() {
        return latestNews;
    }
}