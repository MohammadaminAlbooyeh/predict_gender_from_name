package com.pfe.post.model.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class Media {
  private String url;
  private String type;

  public String getUrl() { return url; }
  public void setUrl(String url) { this.url = url; }
  public String getType() { return type; }
  public void setType(String type) { this.type = type; }
}
