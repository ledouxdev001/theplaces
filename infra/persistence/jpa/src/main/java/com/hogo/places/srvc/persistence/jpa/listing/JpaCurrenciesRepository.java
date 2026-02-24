package com.hogo.places.srvc.persistence.jpa.listing;

import com.hogo.places.srvc.core.system.country.CurrenciesBean;
import com.hogo.places.srvc.core.system.country.CurrenciesRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaCurrenciesRepository extends JpaRepository<CurrenciesBean, String>, CurrenciesRepository {

   @Query("SELECT c " +
           "FROM currencies c " +
           "WHERE c.visible = true")
   List<CurrenciesBean> getAvailableCurrencies();
}
