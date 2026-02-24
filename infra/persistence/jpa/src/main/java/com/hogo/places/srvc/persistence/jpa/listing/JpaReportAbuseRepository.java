package com.hogo.places.srvc.persistence.jpa.listing;

import com.hogo.places.srvc.core.listing.reportabuse.ReportAbuseBean;
import com.hogo.places.srvc.core.listing.reportabuse.ReportAbuseRepository;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaReportAbuseRepository extends JpaRepository<ReportAbuseBean,Long>, ReportAbuseRepository {
}
