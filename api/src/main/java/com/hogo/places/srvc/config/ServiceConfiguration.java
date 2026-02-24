package com.hogo.places.srvc.config;

import com.hogo.places.srvc.core.configuration.Language.LanguageRepository;
import com.hogo.places.srvc.core.configuration.Language.LanguageService;
import com.hogo.places.srvc.core.configuration.social.SocialMediaRepository;
import com.hogo.places.srvc.core.configuration.social.SocialMediaService;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeRepository;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeService;
import com.hogo.places.srvc.core.files.FileService;
import com.hogo.places.srvc.core.listing.image.ListingImageRepository;
import com.hogo.places.srvc.core.listing.image.ListingImageService;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.faq.ListingFaqRepository;
import com.hogo.places.srvc.core.listing.faq.ListingFaqService;
import com.hogo.places.srvc.core.listing.feature.ListingFeatureRepository;
import com.hogo.places.srvc.core.listing.feature.ListingFeatureService;
import com.hogo.places.srvc.core.listing.location.ListingLocationRepository;
import com.hogo.places.srvc.core.listing.location.ListingLocationService;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseRepository;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseService;
import com.hogo.places.srvc.core.listing.claim.ListingClaimRepository;
import com.hogo.places.srvc.core.listing.claim.ListingClaimService;
import com.hogo.places.srvc.core.listing.rating.ListingRatingRepository;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewRepository;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewService;
import com.hogo.places.srvc.core.listing.social.ListingSocialRepository;
import com.hogo.places.srvc.core.listing.social.ListingSocialService;
import com.hogo.places.srvc.core.system.SystemPropertyRepository;
import com.hogo.places.srvc.core.user.images.UserImageRepository;
import com.hogo.places.srvc.core.user.images.UserImageService;
import com.hogo.places.srvc.services.configuration.LanguageServiceImpl;
import com.hogo.places.srvc.services.configuration.SocialMediaServiceImpl;
import com.hogo.places.srvc.services.file.FileServiceImpl;
import com.hogo.places.srvc.services.listing.ListingAbuseServiceImpl;
import com.hogo.places.srvc.services.listing.ListingBadgeServiceImpl;
import com.hogo.places.srvc.services.listing.ListingClaimServiceImpl;
import com.hogo.places.srvc.services.listing.ListingFaqServiceImpl;
import com.hogo.places.srvc.services.listing.ListingFeatureServiceImpl;
import com.hogo.places.srvc.services.listing.ListingImageServiceImpl;
import com.hogo.places.srvc.services.listing.ListingLocationServiceImpl;
import com.hogo.places.srvc.services.listing.ListingReviewServiceImpl;
import com.hogo.places.srvc.services.listing.social.ListingSocialServiceImpl;
import com.hogo.places.srvc.services.user.UserImageServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan({"com.hogo.places.srvc.services"})
public class ServiceConfiguration {

   @Bean
   public ListingLocationService listingLocationService(ListingRepository listingRepository,
                                                        ListingLocationRepository listingLocationRepository) {
      return new ListingLocationServiceImpl(listingRepository, listingLocationRepository);
   }

   @Bean
   public SocialMediaService socialMediaServiceImpl(SocialMediaRepository socialMediaRepository) {
      return new SocialMediaServiceImpl(socialMediaRepository);
   }

   @Bean
   public ListingClaimService listingClaimService(ListingClaimRepository listingClaimRepository) {
      return new ListingClaimServiceImpl(listingClaimRepository);
   }

   @Bean
   public ListingAbuseService listingAbuseService(ListingAbuseRepository listingAbuseRepository) {
      return new ListingAbuseServiceImpl(listingAbuseRepository);
   }

   @Bean
   public ListingReviewService listingReviewService(ListingReviewRepository listingReviewRepository,
                                                    ListingRatingRepository listingRatingRepository,
                                                    ListingBadgeRepository listingBadgeRepository) {
      return new ListingReviewServiceImpl(listingReviewRepository, listingRatingRepository, listingBadgeRepository);
   }

   @Bean
   public ListingFaqService listingFaqService(ListingRepository listingRepository,
                                              ListingFaqRepository listingFaqRepository) {
      return new ListingFaqServiceImpl(listingRepository, listingFaqRepository);
   }

   @Bean
   public ListingSocialService listingSocialService(ListingRepository listingRepository,
                                                    ListingSocialRepository listingSocialRepository) {
      return new ListingSocialServiceImpl(listingRepository, listingSocialRepository);
   }

   @Bean
   public ListingFeatureService listingFeatureService(ListingFeatureRepository listingFeatureRepository,
                                                      ListingRepository listingRepository) {
      return new ListingFeatureServiceImpl(listingFeatureRepository, listingRepository);
   }

   @Bean
   public FileService fileService(SystemPropertyRepository systemPropertyRepository) {
      return new FileServiceImpl(systemPropertyRepository);
   }

   @Bean
   public ListingImageService listingImageService(ListingImageRepository listingImageRepository,
                                                  SystemPropertyRepository systemPropertyRepository,
                                                  ListingRepository listingRepository,
                                                  FileService fileService) {
      return new ListingImageServiceImpl(listingImageRepository, systemPropertyRepository, listingRepository,
              fileService);
   }

   @Bean
   public UserImageService userImageService(UserImageRepository userImageRepository, SystemPropertyRepository systemPropertyRepository,
                                            FileService fileService) {
      return new UserImageServiceImpl(userImageRepository, systemPropertyRepository, fileService);
   }

   @Bean
   public ListingBadgeService listingBadgeService(ListingBadgeRepository listingBadgeRepository){
      return new ListingBadgeServiceImpl(listingBadgeRepository);
   }

   @Bean
   public LanguageService languageService(LanguageRepository languageRepository){
      return new LanguageServiceImpl(languageRepository);
   }
}
