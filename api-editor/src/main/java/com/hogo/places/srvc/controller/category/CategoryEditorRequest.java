package com.hogo.places.srvc.controller.category;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.Pattern;
import java.util.List;

@Getter
@Setter
public class CategoryEditorRequest {
   private Long id;
   @Pattern(regexp = "^(la\\sla-([a-z]+-)?[a-z]+)?$", flags = Pattern.Flag.CANON_EQ, message = "Not a valid icon.")
   private String icon;
   private String image;
   private boolean visible;
   @Pattern(regexp = "^[a-z]+$", flags = Pattern.Flag.CANON_EQ, message = "Not a valid code.")
   private String code;
   private Long parentId;
   private  boolean displayOnHomePage;
   private String homePageColor;
   private List<CategoryImageRequest> categoryImageRequest;
   private List<CategoryDescriptionEditorRequest> descriptions;
}
