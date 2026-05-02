package com.guess.model;

import javax.persistence.*;

@Entity
@Table(name = "celebrity_attributes")
public class CelebrityAttribute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "celebrity_id")
    private Celebrity celebrity;

    @Column(name = "attribute_name")
    private String attributeName;

    @Column(name = "attr_value")
    private String attrValue;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Celebrity getCelebrity() { return celebrity; }
    public void setCelebrity(Celebrity c) { this.celebrity = c; }
    public String getAttributeName() { return attributeName; }
    public void setAttributeName(String n) { this.attributeName = n; }
    public String getAttrValue() { return attrValue; }
    public void setAttrValue(String v) { this.attrValue = v; }
}