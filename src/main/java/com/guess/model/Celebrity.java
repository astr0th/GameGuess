package com.guess.model;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "celebrities")
public class Celebrity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(name = "image_url")
    private String imageUrl;

    @OneToMany(mappedBy = "celebrity",
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER)
    private List<CelebrityAttribute> attributes;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String url) { this.imageUrl = url; }
    public List<CelebrityAttribute> getAttributes() { return attributes; }
    public void setAttributes(List<CelebrityAttribute> a) { this.attributes = a; }
}