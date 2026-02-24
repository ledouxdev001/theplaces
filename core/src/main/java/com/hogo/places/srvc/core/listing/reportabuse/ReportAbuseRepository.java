package com.hogo.places.srvc.core.listing.reportabuse;

import java.util.Optional;

public interface ReportAbuseRepository {

   Optional<ReportAbuseBean> findById(Long id);
   ReportAbuseBean save(ReportAbuseBean reportAbuseBean);
}
