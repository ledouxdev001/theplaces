package com.hogo.places.srvc.core.listing;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.category.ListingCategoryBean;
import com.hogo.places.srvc.core.listing.image.ListingImageBean;
import com.hogo.places.srvc.core.listing.location.ListingLocationBean;
import com.hogo.places.srvc.core.listing.faq.ListingFaqBean;
import com.hogo.places.srvc.core.listing.feature.ListingFeatureBean;
import com.hogo.places.srvc.core.listing.openhour.DayType;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourBean;
import com.hogo.places.srvc.core.listing.social.ListingSocialBean;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MapKey;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Entity(name = "listings")
@Table(name = "listings")
public class ListingBean extends BaseBean implements Serializable, Comparable<ListingBean> {
   private static final long serialVersionUID = 1L;
   
   @Id
   @SequenceGenerator(name = "listings_id_sequence", sequenceName = "listings_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "listings_id_sequence")
   private Long id;

   private boolean agreed;

   private boolean enabled;
   private boolean deleted;
   @Column(name = "email_address")
   private String emailAddress;
   @Column(name = "all_time_opened")
   private boolean allTimeOpened;
   @Column(name = "short_link")
   private String shortLink;
   private BigDecimal price;
   @Column(name = "user_id")
   private Long userId;
   private Long views;
   @Column(name = "user_creation_date")
   private LocalDateTime userCreationDate;
   @Column(name = "publication_date")
   private LocalDateTime publicationDate;

   @Column(nullable = false)
   @Enumerated(EnumType.STRING)
   private ListingStatus status;

   @OneToMany(mappedBy="listingId", targetEntity = ListingDescriptionBean.class,
           cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   @MapKey(name="language")
   private Map<Language, ListingDescriptionBean> descriptions = new LinkedHashMap<>();

   @OneToMany(mappedBy="listingId", targetEntity= ListingImageBean.class,
           cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   @MapKey(name="id")
   private Map<Long, ListingImageBean> images = new LinkedHashMap<>();

   @OneToMany(mappedBy = "listingId", targetEntity = ListingOpenHourBean.class,
           cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   @MapKey(name = "day")
   private Map<DayType, ListingOpenHourBean> openHours = new LinkedHashMap<>();

   @OneToMany(mappedBy = "listingId",
           cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   private List<ListingLocationBean> locations = new ArrayList<>();

   @OneToMany(mappedBy="listingId",
           cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   private List<ListingSocialBean> socialMedias = new ArrayList<>();

   @OneToMany(mappedBy="listingId",
           cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   private List<ListingCategoryBean> categories = new ArrayList<>();

   @OneToMany(mappedBy="listingId",
           cascade = CascadeType.ALL)
   private List<ListingFeatureBean> features = new ArrayList<>();

   @OneToMany(mappedBy="listingId",
           cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   private List<ListingFaqBean> faqs = new ArrayList<>();

   public void addDescription(ListingDescriptionBean description) {
      descriptions.put(description.getLanguage(), description);
   }

   public Map<Language, ListingDescriptionBean> getDescriptions() {
      return Collections.unmodifiableMap(descriptions);
   }

   public void setDescriptions(Map<Language, ListingDescriptionBean> descriptions) {
      this.descriptions = descriptions;
   }

   public boolean isEnabled() {
      return enabled;
   }

   public void setEnabled(boolean enabled) {
      this.enabled = enabled;
   }

   public boolean isDeleted() {
      return deleted;
   }

   public void setDeleted(boolean deleted) {
      this.deleted = deleted;
   }

   public String getEmailAddress() {
      return emailAddress;
   }

   public Long getUserId() {
      return userId;
   }

   public void setUserId(Long userId) {
      this.userId = userId;
   }

   public void setEmailAddress(String emailAddress) {
      this.emailAddress = emailAddress;
   }

   public boolean isAllTimeOpened() {
      return allTimeOpened;
   }

   public void setAllTimeOpened(boolean allTimeOpened) {
      this.allTimeOpened = allTimeOpened;
   }

   public String getShortLink() {
      return shortLink;
   }

   public void setShortLink(String shortLink) {
      this.shortLink = shortLink;
   }

   public BigDecimal getPrice() {
      return price;
   }

   public void setPrice(BigDecimal price) {
      this.price = price;
   }

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public boolean isAgreed() {
      return agreed;
   }

   public void setAgreed(boolean agreed) {
      this.agreed = agreed;
   }

   public Long getViews() {
      return views;
   }

   public void setViews(Long views) {
      this.views = views;
   }

   public LocalDateTime getUserCreationDate() {
      return userCreationDate;
   }

   public void setUserCreationDate(LocalDateTime userCreationDate) {
      this.userCreationDate = userCreationDate;
   }

   public LocalDateTime getPublicationDate() {
      return publicationDate;
   }

   public void setPublicationDate(LocalDateTime publicationDate) {
      this.publicationDate = publicationDate;
   }

   public void setImages(Map<Long, ListingImageBean> images) {
      this.images = images;
   }

   public void setOpenHours(Map<DayType, ListingOpenHourBean> openHours) {
      this.openHours = openHours;
   }

   public List<ListingSocialBean> getSocialMedias() {
      return Collections.unmodifiableList(socialMedias);
   }

   public void setSocialMedias(List<ListingSocialBean> socialMedias) {
      this.socialMedias = socialMedias;
   }

   public boolean addSocialMedia(ListingSocialBean listingSocialBean) {
      return socialMedias.add(listingSocialBean);
   }

   public void addImage(ListingImageBean image) {
      images.put(image.getId(), image);
   }

   public Map<Long, ListingImageBean> getImages() {
      return Collections.unmodifiableMap(images);
   }

   public void setImages(ListingImageBean image) {
      images.put(image.getId(), image);
   }

   public Map<DayType, ListingOpenHourBean> getOpenHours() {
      return Collections.unmodifiableMap(openHours);
   }

   public void setOpenHours(ListingOpenHourBean openHour) {
      openHours.put(openHour.getDays(), openHour);
   }

   public List<ListingLocationBean> getLocations() {
      return Collections.unmodifiableList(locations);
   }

   public void setLocations(List<ListingLocationBean> locations) {
      this.locations = locations;
   }

   public boolean addLocation(ListingLocationBean listingLocationBean) {
      return locations.add(listingLocationBean);
   }

   public List<ListingCategoryBean> getCategories() {
      return Collections.unmodifiableList(categories);
   }

   public void setCategories(List<ListingCategoryBean> categories) {
      this.categories = categories;
   }

   public boolean addCategory(ListingCategoryBean listingCategoryBean) {
      return categories.add(listingCategoryBean);
   }

   public List<ListingFeatureBean> getFeatures() {
      return Collections.unmodifiableList(features);
   }

   public boolean addFeature(ListingFeatureBean listingFeatureBean) {
      return features.add(listingFeatureBean);
   }

   public void setFeatures(List<ListingFeatureBean> features) {
      this.features = features;
   }

   public List<ListingFaqBean> getFaqs() {
      return Collections.unmodifiableList(faqs);
   }

   public void setFaqs(List<ListingFaqBean> faqs) {
      this.faqs = faqs;
   }

   public boolean addListingFaq(ListingFaqBean listingFaqBean) {
      return faqs.add(listingFaqBean);
   }

   public ListingStatus getStatus() {
      return status;
   }

   public void setStatus(ListingStatus status) {
      this.status = status;
   }

   @Override
   public int compareTo(ListingBean o) {
      return 0;
   }

}
