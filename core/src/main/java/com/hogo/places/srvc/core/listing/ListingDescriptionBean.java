package com.hogo.places.srvc.core.listing;

import com.hogo.places.srvc.core.Description;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;


@Entity(name = "listing_descriptions")
@Table(name = "listing_descriptions")
public class ListingDescriptionBean extends Description implements Comparable<ListingDescriptionBean> {
   private static final long serialVersionUID = 1L;

   @Id
   @SequenceGenerator(name = "listing_descriptions_id_sequence", sequenceName = "listing_descriptions_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "listing_descriptions_id_sequence")
   private Long id;

   @Column(name = "listing_id")
   private Long listingId;

   @Column(name = "tag_line")
   private String tagLine;

   @Column(name = "tags")
   private String tags;

   @Override
   public Long getId() {
      return this.id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public Long getListingId() {
      return listingId;
   }

   public void setListingId(Long listingId) {
      this.listingId = listingId;
   }

   public String getTagLine() {
      return tagLine;
   }

   public void setTagLine(String tagLine) {
      this.tagLine = tagLine;
   }

   public String getTags() {
      return tags;
   }

   public void setTags(String tags) {
      this.tags = tags;
   }

   @Override
   public int compareTo(ListingDescriptionBean o) {
      return getName().compareTo(o.getName());
   }
}
