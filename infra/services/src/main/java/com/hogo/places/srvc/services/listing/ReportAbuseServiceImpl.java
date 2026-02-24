package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.listing.reportabuse.ReportAbuseBean;
import com.hogo.places.srvc.core.listing.reportabuse.ReportAbuseRepository;
import com.hogo.places.srvc.core.listing.reportabuse.ReportAbuseService;
import org.springframework.stereotype.Service;

@Service
public class ReportAbuseServiceImpl implements ReportAbuseService {

   private ReportAbuseRepository reportAbuseRepository;
   public ReportAbuseServiceImpl(ReportAbuseRepository reportAbuseRepository) {
      this.reportAbuseRepository = reportAbuseRepository;
   }
   @Override
   public ReportAbuseBean saveReportAbuse(String complain, Long listingId) {
      ReportAbuseBean reportAbuseBean = new ReportAbuseBean();
      reportAbuseBean.setComplain(complain);
      reportAbuseBean.setListingId(listingId);
      return reportAbuseRepository.save(reportAbuseBean);
   }
}
