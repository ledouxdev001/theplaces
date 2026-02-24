package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.configuration.category.AddCategoryDescriptionRequest;
import com.hogo.places.srvc.core.configuration.category.AddCategoryRequest;
import com.hogo.places.srvc.core.configuration.category.CategoryBean;
import com.hogo.places.srvc.core.configuration.category.CategoryRepository;
import com.hogo.places.srvc.core.configuration.category.CategoryService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class UpdateDataByEditorCategoryServiceImplTest implements WithAssertions {

   @Mock
   private CategoryRepository categoryRepository;
   @Captor
   private ArgumentCaptor<CategoryBean> beanArgumentCaptor;
   private CategoryService categoryService;

   @BeforeEach
   void setUp() {
      categoryService = new CategoryServiceImpl(categoryRepository, null);

      CategoryBean categoryBean = new CategoryBean();
      categoryBean.setId(1L);
      categoryBean.setCode("care");

      Mockito.when(categoryRepository.findById(Mockito.anyLong())).thenReturn(Optional.empty());
      Mockito.when(categoryRepository.saveAndFlush(Mockito.any(CategoryBean.class))).thenReturn(categoryBean);
   }

   @Test
   void updateCategoriesData() {
      AddCategoryRequest addCategoryRequestone = AddCategoryRequest.builder()
              .id(1L)
              .code("media")
              .image("/v1/images/media")
              .parentId(null)
              .displayOnHomePage(true)
              .homePageColor("primary")
              .icon("la la-icon")
              .descriptions(List.of(AddCategoryDescriptionRequest.builder()
                                           .id(1L)
                                           .categoryId(1L)
                                           .name("MediaFr")
                                           .language(Language.FR)
                                           .build(),
                                     AddCategoryDescriptionRequest.builder()
                                             .id(2L)
                                             .categoryId(1L)
                                             .name("MediaEN")
                                             .language(Language.EN)
                                             .build())
                              )
              .build();
      List<AddCategoryRequest> categoryRequests = List.of(addCategoryRequestone);

      categoryService.updateCategoriesData(categoryRequests);

      Mockito.verify(categoryRepository).save(beanArgumentCaptor.capture());
      CategoryBean actualCategoryBean = beanArgumentCaptor.getValue();

      assertThat(actualCategoryBean).isNotNull();
      assertThat(actualCategoryBean.getCode()).isEqualToIgnoringCase("care");
      assertThat(actualCategoryBean.getDescriptions()).containsKey(Language.FR);
      assertThat(actualCategoryBean.getDescriptions().get(Language.FR).getName()).isEqualToIgnoringCase("mediafr");
   }
}