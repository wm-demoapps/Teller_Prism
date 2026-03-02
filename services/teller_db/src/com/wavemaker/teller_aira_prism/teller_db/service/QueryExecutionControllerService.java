package com.wavemaker.teller_aira_prism.teller_db.service;


import com.wavemaker.teller_aira_prism.teller_db.model.*;
import com.wavemaker.teller_aira_prism.teller_db.model.ExportOptions;
import com.wavemaker.teller_aira_prism.teller_db.model.Page;
import com.wavemaker.teller_aira_prism.teller_db.model.StringWrapper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.lang.Object;
import org.springframework.util.MultiValueMap;
import feign.*;

public interface QueryExecutionControllerService {

  /**
   * 
   * Query to fetch LoggedIn user details
    * @param loggedInUser  (required)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return Page
   */
  @RequestLine("GET /teller_db/queryExecutor/queries/getLoggedInUserDetails?loggedInUser={loggedInUser}&page={page}&size={size}&sort={sort}")
  @Headers({
    "Accept: */*",  })
  Page dbTellerDbQueryExecutionControllerExecuteGetLoggedInUserDetails(@Param("loggedInUser") String loggedInUser, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Query to fetch LoggedIn user details
     * Note, this is equivalent to the other <code>dbTellerDbQueryExecutionControllerExecuteGetLoggedInUserDetails</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbQueryExecutionControllerExecuteGetLoggedInUserDetailsQueryParams} class that allows for
     * building up this map in a fluent style.
     * @param queryParams Map of query parameters as name-value pairs
     *   <p>The following elements may be specified in the query map:</p>
     *   <ul>
     *   <li>loggedInUser -  (required)</li>
     *   <li>page -  (optional, default to 0)</li>
     *   <li>size -  (optional, default to 20)</li>
     *   <li>sort -  (optional)</li>
     *   </ul>
     * @return Page
     */
    @RequestLine("GET /teller_db/queryExecutor/queries/getLoggedInUserDetails?loggedInUser={loggedInUser}&page={page}&size={size}&sort={sort}")
    @Headers({
    "Accept: */*",    })
    Page dbTellerDbQueryExecutionControllerExecuteGetLoggedInUserDetails
    (@QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Returns downloadable file url for query getLoggedInUserDetails
    * @param body  (required)
    * @param loggedInUser  (required)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return StringWrapper
   */
  @RequestLine("POST /teller_db/queryExecutor/queries/getLoggedInUserDetails/export?loggedInUser={loggedInUser}&page={page}&size={size}&sort={sort}")
  @Headers({
    "Content-Type: */*",
    "Accept: */*",  })
  StringWrapper dbTellerDbQueryExecutionControllerExportGetLoggedInUserDetails(ExportOptions body, @Param("loggedInUser") String loggedInUser, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Returns downloadable file url for query getLoggedInUserDetails
     * Note, this is equivalent to the other <code>dbTellerDbQueryExecutionControllerExportGetLoggedInUserDetails</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbQueryExecutionControllerExportGetLoggedInUserDetailsQueryParams} class that allows for
     * building up this map in a fluent style.
     * @param body  (required)
     * @param queryParams Map of query parameters as name-value pairs
     *   <p>The following elements may be specified in the query map:</p>
     *   <ul>
     *   <li>loggedInUser -  (required)</li>
     *   <li>page -  (optional, default to 0)</li>
     *   <li>size -  (optional, default to 20)</li>
     *   <li>sort -  (optional)</li>
     *   </ul>
     * @return StringWrapper
     */
    @RequestLine("POST /teller_db/queryExecutor/queries/getLoggedInUserDetails/export?loggedInUser={loggedInUser}&page={page}&size={size}&sort={sort}")
    @Headers({
    "Content-Type: */*",
    "Accept: */*",    })
    StringWrapper dbTellerDbQueryExecutionControllerExportGetLoggedInUserDetails
    (ExportOptions body, @QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

}
