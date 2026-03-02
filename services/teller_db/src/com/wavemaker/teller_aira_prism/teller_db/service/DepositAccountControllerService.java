package com.wavemaker.teller_aira_prism.teller_db.service;


import com.wavemaker.teller_aira_prism.teller_db.model.*;
import com.wavemaker.teller_aira_prism.teller_db.model.AggregationInfo;
import com.wavemaker.teller_aira_prism.teller_db.model.DataExportOptions;
import com.wavemaker.teller_aira_prism.teller_db.model.DepositAccount;
import com.wavemaker.teller_aira_prism.teller_db.model.Downloadable;
import com.wavemaker.teller_aira_prism.teller_db.model.Page;
import com.wavemaker.teller_aira_prism.teller_db.model.QueryFilter;
import com.wavemaker.teller_aira_prism.teller_db.model.StringWrapper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.lang.Object;
import org.springframework.util.MultiValueMap;
import feign.*;

public interface DepositAccountControllerService {

  /**
   * 
   * Returns the total count of DepositAccount instances matching the optional query (q) request param.
    * @param q conditions to filter the results (optional)
   * @return Long
   */
  @RequestLine("GET /teller_db/DepositAccount/count?q={q}")
  @Headers({
    "Accept: */*",  })
  Long dbTellerDbDepositAccountControllerCountDepositAccounts(@Param("q") String q);


    /**
     * 
     * Returns the total count of DepositAccount instances matching the optional query (q) request param.
     * Note, this is equivalent to the other <code>dbTellerDbDepositAccountControllerCountDepositAccounts</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbDepositAccountControllerCountDepositAccountsQueryParams} class that allows for
     * building up this map in a fluent style.
     * @param queryParams Map of query parameters as name-value pairs
     *   <p>The following elements may be specified in the query map:</p>
     *   <ul>
     *   <li>q - conditions to filter the results (optional)</li>
     *   </ul>
     * @return Long
     */
    @RequestLine("GET /teller_db/DepositAccount/count?q={q}")
    @Headers({
    "Accept: */*",    })
    Long dbTellerDbDepositAccountControllerCountDepositAccounts
    (@QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Creates a new DepositAccount instance.
    * @param body  (required)
   * @return DepositAccount
   */
  @RequestLine("POST /teller_db/DepositAccount")
  @Headers({
    "Content-Type: */*",
    "Accept: */*",  })
  DepositAccount dbTellerDbDepositAccountControllerCreateDepositAccount(DepositAccount body);

  /**
   * 
   * Deletes the DepositAccount instance associated with the given id.
    * @param id  (required)
   * @return Boolean
   */
  @RequestLine("DELETE /teller_db/DepositAccount/{id}")
  @Headers({
    "Content-Type: application/json",
    "Accept: */*",  })
  Boolean dbTellerDbDepositAccountControllerDeleteDepositAccount(@Param("id") Integer id);

  /**
   * 
   * Updates the DepositAccount instance associated with the given id.
    * @param body  (required)
    * @param id  (required)
   * @return DepositAccount
   */
  @RequestLine("PUT /teller_db/DepositAccount/{id}")
  @Headers({
    "Content-Type: */*",
    "Accept: */*",  })
  DepositAccount dbTellerDbDepositAccountControllerEditDepositAccount(DepositAccount body, @Param("id") Integer id);

  /**
   * 
   * Returns downloadable file for the data matching the optional query (q) request param.
    * @param exportType  (required)
    * @param q conditions to filter the results (optional)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return Downloadable
   */
  @RequestLine("GET /teller_db/DepositAccount/export/{exportType}?q={q}&page={page}&size={size}&sort={sort}")
  @Headers({
    "Accept: application/octet-stream",  })
  Downloadable dbTellerDbDepositAccountControllerExportDepositAccounts(@Param("exportType") String exportType, @Param("q") String q, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Returns downloadable file for the data matching the optional query (q) request param.
     * Note, this is equivalent to the other <code>dbTellerDbDepositAccountControllerExportDepositAccounts</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbDepositAccountControllerExportDepositAccountsQueryParams} class that allows for
     * building up this map in a fluent style.
     * @param exportType  (required)
     * @param queryParams Map of query parameters as name-value pairs
     *   <p>The following elements may be specified in the query map:</p>
     *   <ul>
     *   <li>q - conditions to filter the results (optional)</li>
     *   <li>page -  (optional, default to 0)</li>
     *   <li>size -  (optional, default to 20)</li>
     *   <li>sort -  (optional)</li>
     *   </ul>
     * @return Downloadable
     */
    @RequestLine("GET /teller_db/DepositAccount/export/{exportType}?q={q}&page={page}&size={size}&sort={sort}")
    @Headers({
    "Accept: application/octet-stream",    })
    Downloadable dbTellerDbDepositAccountControllerExportDepositAccounts
    (@Param("exportType") String exportType, @QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Returns a URL to download a file for the data matching the optional query (q) request param and the required fields provided in the Export Options.
    * @param body  (required)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return StringWrapper
   */
  @RequestLine("POST /teller_db/DepositAccount/export?page={page}&size={size}&sort={sort}")
  @Headers({
    "Content-Type: application/json",
    "Accept: */*",  })
  StringWrapper dbTellerDbDepositAccountControllerExportDepositAccountsAndGetURL(DataExportOptions body, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Returns a URL to download a file for the data matching the optional query (q) request param and the required fields provided in the Export Options.
     * Note, this is equivalent to the other <code>dbTellerDbDepositAccountControllerExportDepositAccountsAndGetURL</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbDepositAccountControllerExportDepositAccountsAndGetURLQueryParams} class that allows for
     * building up this map in a fluent style.
     * @param body  (required)
     * @param queryParams Map of query parameters as name-value pairs
     *   <p>The following elements may be specified in the query map:</p>
     *   <ul>
     *   <li>page -  (optional, default to 0)</li>
     *   <li>size -  (optional, default to 20)</li>
     *   <li>sort -  (optional)</li>
     *   </ul>
     * @return StringWrapper
     */
    @RequestLine("POST /teller_db/DepositAccount/export?page={page}&size={size}&sort={sort}")
    @Headers({
    "Content-Type: application/json",
    "Accept: */*",    })
    StringWrapper dbTellerDbDepositAccountControllerExportDepositAccountsAndGetURL
    (DataExportOptions body, @QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Returns the paginated list of DepositAccount instances matching the optional query (q) request param. This API should be used only if the query string is too big to fit in GET request with request param. The request has to made in application/x-www-form-urlencoded format.
    * @param q conditions to filter the results (optional)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return Page
   */
  @RequestLine("POST /teller_db/DepositAccount/filter?q={q}&page={page}&size={size}&sort={sort}")
  @Headers({
    "Content-Type: application/json",
    "Accept: */*",  })
  Page dbTellerDbDepositAccountControllerFilterDepositAccounts(@Param("q") String q, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Returns the paginated list of DepositAccount instances matching the optional query (q) request param. This API should be used only if the query string is too big to fit in GET request with request param. The request has to made in application/x-www-form-urlencoded format.
     * Note, this is equivalent to the other <code>dbTellerDbDepositAccountControllerFilterDepositAccounts</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbDepositAccountControllerFilterDepositAccountsQueryParams} class that allows for
     * building up this map in a fluent style.
     * @param queryParams Map of query parameters as name-value pairs
     *   <p>The following elements may be specified in the query map:</p>
     *   <ul>
     *   <li>q - conditions to filter the results (optional)</li>
     *   <li>page -  (optional, default to 0)</li>
     *   <li>size -  (optional, default to 20)</li>
     *   <li>sort -  (optional)</li>
     *   </ul>
     * @return Page
     */
    @RequestLine("POST /teller_db/DepositAccount/filter?q={q}&page={page}&size={size}&sort={sort}")
    @Headers({
    "Content-Type: application/json",
    "Accept: */*",    })
    Page dbTellerDbDepositAccountControllerFilterDepositAccounts
    (@QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Returns the paginated list of DepositAccount instances matching the optional query (q) request param. If there is no query provided, it returns all the instances. Pagination &amp; Sorting parameters such as page&amp; size, sort can be sent as request parameters. The sort value should be a comma separated list of field names &amp; optional sort order to sort the data on. eg: field1 asc, field2 desc etc 
    * @param q conditions to filter the results (optional)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return Page
   */
  @RequestLine("GET /teller_db/DepositAccount?q={q}&page={page}&size={size}&sort={sort}")
  @Headers({
    "Accept: */*",  })
  Page dbTellerDbDepositAccountControllerFindDepositAccounts(@Param("q") String q, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Returns the paginated list of DepositAccount instances matching the optional query (q) request param. If there is no query provided, it returns all the instances. Pagination &amp; Sorting parameters such as page&amp; size, sort can be sent as request parameters. The sort value should be a comma separated list of field names &amp; optional sort order to sort the data on. eg: field1 asc, field2 desc etc 
     * Note, this is equivalent to the other <code>dbTellerDbDepositAccountControllerFindDepositAccounts</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbDepositAccountControllerFindDepositAccountsQueryParams} class that allows for
     * building up this map in a fluent style.
     * @param queryParams Map of query parameters as name-value pairs
     *   <p>The following elements may be specified in the query map:</p>
     *   <ul>
     *   <li>q - conditions to filter the results (optional)</li>
     *   <li>page -  (optional, default to 0)</li>
     *   <li>size -  (optional, default to 20)</li>
     *   <li>sort -  (optional)</li>
     *   </ul>
     * @return Page
     */
    @RequestLine("GET /teller_db/DepositAccount?q={q}&page={page}&size={size}&sort={sort}")
    @Headers({
    "Accept: */*",    })
    Page dbTellerDbDepositAccountControllerFindDepositAccounts
    (@QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Returns the DepositAccount instance associated with the given id.
    * @param id  (required)
   * @return DepositAccount
   */
  @RequestLine("GET /teller_db/DepositAccount/{id}")
  @Headers({
    "Accept: */*",  })
  DepositAccount dbTellerDbDepositAccountControllerGetDepositAccount(@Param("id") Integer id);

  /**
   * 
   * Returns aggregated result with given aggregation info
    * @param body  (required)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return Page
   */
  @RequestLine("POST /teller_db/DepositAccount/aggregations?page={page}&size={size}&sort={sort}")
  @Headers({
    "Content-Type: */*",
    "Accept: */*",  })
  Page dbTellerDbDepositAccountControllerGetDepositAccountAggregatedValues(AggregationInfo body, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Returns aggregated result with given aggregation info
     * Note, this is equivalent to the other <code>dbTellerDbDepositAccountControllerGetDepositAccountAggregatedValues</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbDepositAccountControllerGetDepositAccountAggregatedValuesQueryParams} class that allows for
     * building up this map in a fluent style.
     * @param body  (required)
     * @param queryParams Map of query parameters as name-value pairs
     *   <p>The following elements may be specified in the query map:</p>
     *   <ul>
     *   <li>page -  (optional, default to 0)</li>
     *   <li>size -  (optional, default to 20)</li>
     *   <li>sort -  (optional)</li>
     *   </ul>
     * @return Page
     */
    @RequestLine("POST /teller_db/DepositAccount/aggregations?page={page}&size={size}&sort={sort}")
    @Headers({
    "Content-Type: */*",
    "Accept: */*",    })
    Page dbTellerDbDepositAccountControllerGetDepositAccountAggregatedValues
    (AggregationInfo body, @QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Partially updates the DepositAccount instance associated with the given id.
    * @param body  (required)
    * @param id  (required)
   * @return DepositAccount
   */
  @RequestLine("PATCH /teller_db/DepositAccount/{id}")
  @Headers({
    "Content-Type: */*",
    "Accept: */*",  })
  DepositAccount dbTellerDbDepositAccountControllerPatchDepositAccount(DepositAccount body, @Param("id") Integer id);

  /**
   * 
   * Returns the list of DepositAccount instances matching the search criteria.
    * @param body  (required)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return Page
   */
  @RequestLine("POST /teller_db/DepositAccount/search?page={page}&size={size}&sort={sort}")
  @Headers({
    "Content-Type: */*",
    "Accept: */*",  })
  Page dbTellerDbDepositAccountControllerSearchDepositAccountsByQueryFilters(List<QueryFilter> body, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Returns the list of DepositAccount instances matching the search criteria.
     * Note, this is equivalent to the other <code>dbTellerDbDepositAccountControllerSearchDepositAccountsByQueryFilters</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbDepositAccountControllerSearchDepositAccountsByQueryFiltersQueryParams} class that allows for
     * building up this map in a fluent style.
     * @param body  (required)
     * @param queryParams Map of query parameters as name-value pairs
     *   <p>The following elements may be specified in the query map:</p>
     *   <ul>
     *   <li>page -  (optional, default to 0)</li>
     *   <li>size -  (optional, default to 20)</li>
     *   <li>sort -  (optional)</li>
     *   </ul>
     * @return Page
     */
    @RequestLine("POST /teller_db/DepositAccount/search?page={page}&size={size}&sort={sort}")
    @Headers({
    "Content-Type: */*",
    "Accept: */*",    })
    Page dbTellerDbDepositAccountControllerSearchDepositAccountsByQueryFilters
    (List<QueryFilter> body, @QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

}
