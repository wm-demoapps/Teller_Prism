package com.wavemaker.teller_aira_prism.teller_db.service;


import com.wavemaker.teller_aira_prism.teller_db.model.*;
import com.wavemaker.teller_aira_prism.teller_db.model.Account;
import com.wavemaker.teller_aira_prism.teller_db.model.AggregationInfo;
import com.wavemaker.teller_aira_prism.teller_db.model.DataExportOptions;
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

public interface AccountControllerService {

  /**
   * 
   * Returns the total count of Account instances matching the optional query (q) request param.
    * @param q conditions to filter the results (optional)
   * @return Long
   */
  @RequestLine("GET /teller_db/Account/count?q={q}")
  @Headers({
    "Accept: */*",  })
  Long dbTellerDbAccountControllerCountAccounts(@Param("q") String q);


    /**
     * 
     * Returns the total count of Account instances matching the optional query (q) request param.
     * Note, this is equivalent to the other <code>dbTellerDbAccountControllerCountAccounts</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbAccountControllerCountAccountsQueryParams} class that allows for
     * building up this map in a fluent style.
     * @param queryParams Map of query parameters as name-value pairs
     *   <p>The following elements may be specified in the query map:</p>
     *   <ul>
     *   <li>q - conditions to filter the results (optional)</li>
     *   </ul>
     * @return Long
     */
    @RequestLine("GET /teller_db/Account/count?q={q}")
    @Headers({
    "Accept: */*",    })
    Long dbTellerDbAccountControllerCountAccounts
    (@QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Creates a new Account instance.
    * @param body  (required)
   * @return Account
   */
  @RequestLine("POST /teller_db/Account")
  @Headers({
    "Content-Type: */*",
    "Accept: */*",  })
  Account dbTellerDbAccountControllerCreateAccount(Account body);

  /**
   * 
   * Deletes the Account instance associated with the given id.
    * @param id  (required)
   * @return Boolean
   */
  @RequestLine("DELETE /teller_db/Account/{id}")
  @Headers({
    "Content-Type: application/json",
    "Accept: */*",  })
  Boolean dbTellerDbAccountControllerDeleteAccount(@Param("id") Integer id);

  /**
   * 
   * Updates the Account instance associated with the given id.
    * @param body  (required)
    * @param id  (required)
   * @return Account
   */
  @RequestLine("PUT /teller_db/Account/{id}")
  @Headers({
    "Content-Type: */*",
    "Accept: */*",  })
  Account dbTellerDbAccountControllerEditAccount(Account body, @Param("id") Integer id);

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
  @RequestLine("GET /teller_db/Account/export/{exportType}?q={q}&page={page}&size={size}&sort={sort}")
  @Headers({
    "Accept: application/octet-stream",  })
  Downloadable dbTellerDbAccountControllerExportAccounts(@Param("exportType") String exportType, @Param("q") String q, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Returns downloadable file for the data matching the optional query (q) request param.
     * Note, this is equivalent to the other <code>dbTellerDbAccountControllerExportAccounts</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbAccountControllerExportAccountsQueryParams} class that allows for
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
    @RequestLine("GET /teller_db/Account/export/{exportType}?q={q}&page={page}&size={size}&sort={sort}")
    @Headers({
    "Accept: application/octet-stream",    })
    Downloadable dbTellerDbAccountControllerExportAccounts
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
  @RequestLine("POST /teller_db/Account/export?page={page}&size={size}&sort={sort}")
  @Headers({
    "Content-Type: application/json",
    "Accept: */*",  })
  StringWrapper dbTellerDbAccountControllerExportAccountsAndGetURL(DataExportOptions body, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Returns a URL to download a file for the data matching the optional query (q) request param and the required fields provided in the Export Options.
     * Note, this is equivalent to the other <code>dbTellerDbAccountControllerExportAccountsAndGetURL</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbAccountControllerExportAccountsAndGetURLQueryParams} class that allows for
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
    @RequestLine("POST /teller_db/Account/export?page={page}&size={size}&sort={sort}")
    @Headers({
    "Content-Type: application/json",
    "Accept: */*",    })
    StringWrapper dbTellerDbAccountControllerExportAccountsAndGetURL
    (DataExportOptions body, @QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Returns the paginated list of Account instances matching the optional query (q) request param. This API should be used only if the query string is too big to fit in GET request with request param. The request has to made in application/x-www-form-urlencoded format.
    * @param q conditions to filter the results (optional)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return Page
   */
  @RequestLine("POST /teller_db/Account/filter?q={q}&page={page}&size={size}&sort={sort}")
  @Headers({
    "Content-Type: application/json",
    "Accept: */*",  })
  Page dbTellerDbAccountControllerFilterAccounts(@Param("q") String q, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Returns the paginated list of Account instances matching the optional query (q) request param. This API should be used only if the query string is too big to fit in GET request with request param. The request has to made in application/x-www-form-urlencoded format.
     * Note, this is equivalent to the other <code>dbTellerDbAccountControllerFilterAccounts</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbAccountControllerFilterAccountsQueryParams} class that allows for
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
    @RequestLine("POST /teller_db/Account/filter?q={q}&page={page}&size={size}&sort={sort}")
    @Headers({
    "Content-Type: application/json",
    "Accept: */*",    })
    Page dbTellerDbAccountControllerFilterAccounts
    (@QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Returns the paginated list of Account instances matching the optional query (q) request param. If there is no query provided, it returns all the instances. Pagination &amp; Sorting parameters such as page&amp; size, sort can be sent as request parameters. The sort value should be a comma separated list of field names &amp; optional sort order to sort the data on. eg: field1 asc, field2 desc etc 
    * @param q conditions to filter the results (optional)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return Page
   */
  @RequestLine("GET /teller_db/Account?q={q}&page={page}&size={size}&sort={sort}")
  @Headers({
    "Accept: */*",  })
  Page dbTellerDbAccountControllerFindAccounts(@Param("q") String q, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Returns the paginated list of Account instances matching the optional query (q) request param. If there is no query provided, it returns all the instances. Pagination &amp; Sorting parameters such as page&amp; size, sort can be sent as request parameters. The sort value should be a comma separated list of field names &amp; optional sort order to sort the data on. eg: field1 asc, field2 desc etc 
     * Note, this is equivalent to the other <code>dbTellerDbAccountControllerFindAccounts</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbAccountControllerFindAccountsQueryParams} class that allows for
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
    @RequestLine("GET /teller_db/Account?q={q}&page={page}&size={size}&sort={sort}")
    @Headers({
    "Accept: */*",    })
    Page dbTellerDbAccountControllerFindAccounts
    (@QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Gets the depositAccounts instance associated with the given id.
    * @param id  (required)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return Page
   */
  @RequestLine("GET /teller_db/Account/{id}/depositAccounts?page={page}&size={size}&sort={sort}")
  @Headers({
    "Accept: */*",  })
  Page dbTellerDbAccountControllerFindAssociatedDepositAccounts(@Param("id") Integer id, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Gets the depositAccounts instance associated with the given id.
     * Note, this is equivalent to the other <code>dbTellerDbAccountControllerFindAssociatedDepositAccounts</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbAccountControllerFindAssociatedDepositAccountsQueryParams} class that allows for
     * building up this map in a fluent style.
     * @param id  (required)
     * @param queryParams Map of query parameters as name-value pairs
     *   <p>The following elements may be specified in the query map:</p>
     *   <ul>
     *   <li>page -  (optional, default to 0)</li>
     *   <li>size -  (optional, default to 20)</li>
     *   <li>sort -  (optional)</li>
     *   </ul>
     * @return Page
     */
    @RequestLine("GET /teller_db/Account/{id}/depositAccounts?page={page}&size={size}&sort={sort}")
    @Headers({
    "Accept: */*",    })
    Page dbTellerDbAccountControllerFindAssociatedDepositAccounts
    (@Param("id") Integer id, @QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Gets the transactionHistories instance associated with the given id.
    * @param id  (required)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return Page
   */
  @RequestLine("GET /teller_db/Account/{id}/transactionHistories?page={page}&size={size}&sort={sort}")
  @Headers({
    "Accept: */*",  })
  Page dbTellerDbAccountControllerFindAssociatedTransactionHistories(@Param("id") Integer id, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Gets the transactionHistories instance associated with the given id.
     * Note, this is equivalent to the other <code>dbTellerDbAccountControllerFindAssociatedTransactionHistories</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbAccountControllerFindAssociatedTransactionHistoriesQueryParams} class that allows for
     * building up this map in a fluent style.
     * @param id  (required)
     * @param queryParams Map of query parameters as name-value pairs
     *   <p>The following elements may be specified in the query map:</p>
     *   <ul>
     *   <li>page -  (optional, default to 0)</li>
     *   <li>size -  (optional, default to 20)</li>
     *   <li>sort -  (optional)</li>
     *   </ul>
     * @return Page
     */
    @RequestLine("GET /teller_db/Account/{id}/transactionHistories?page={page}&size={size}&sort={sort}")
    @Headers({
    "Accept: */*",    })
    Page dbTellerDbAccountControllerFindAssociatedTransactionHistories
    (@Param("id") Integer id, @QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Returns the Account instance associated with the given id.
    * @param id  (required)
   * @return Account
   */
  @RequestLine("GET /teller_db/Account/{id}")
  @Headers({
    "Accept: */*",  })
  Account dbTellerDbAccountControllerGetAccount(@Param("id") Integer id);

  /**
   * 
   * Returns aggregated result with given aggregation info
    * @param body  (required)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return Page
   */
  @RequestLine("POST /teller_db/Account/aggregations?page={page}&size={size}&sort={sort}")
  @Headers({
    "Content-Type: */*",
    "Accept: */*",  })
  Page dbTellerDbAccountControllerGetAccountAggregatedValues(AggregationInfo body, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Returns aggregated result with given aggregation info
     * Note, this is equivalent to the other <code>dbTellerDbAccountControllerGetAccountAggregatedValues</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbAccountControllerGetAccountAggregatedValuesQueryParams} class that allows for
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
    @RequestLine("POST /teller_db/Account/aggregations?page={page}&size={size}&sort={sort}")
    @Headers({
    "Content-Type: */*",
    "Accept: */*",    })
    Page dbTellerDbAccountControllerGetAccountAggregatedValues
    (AggregationInfo body, @QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

  /**
   * 
   * Returns the matching Account with given unique key values.
    * @param accountNumber  (required)
   * @return Account
   */
  @RequestLine("GET /teller_db/Account/accountNumber/{accountNumber}")
  @Headers({
    "Accept: */*",  })
  Account dbTellerDbAccountControllerGetByAccountNumber(@Param("accountNumber") Integer accountNumber);

  /**
   * 
   * Partially updates the Account instance associated with the given id.
    * @param body  (required)
    * @param id  (required)
   * @return Account
   */
  @RequestLine("PATCH /teller_db/Account/{id}")
  @Headers({
    "Content-Type: */*",
    "Accept: */*",  })
  Account dbTellerDbAccountControllerPatchAccount(Account body, @Param("id") Integer id);

  /**
   * 
   * Returns the list of Account instances matching the search criteria.
    * @param body  (required)
    * @param page  (optional, default to 0)
    * @param size  (optional, default to 20)
    * @param sort  (optional)
   * @return Page
   */
  @RequestLine("POST /teller_db/Account/search?page={page}&size={size}&sort={sort}")
  @Headers({
    "Content-Type: */*",
    "Accept: */*",  })
  Page dbTellerDbAccountControllerSearchAccountsByQueryFilters(List<QueryFilter> body, @Param("page") Integer page, @Param("size") Integer size, @Param("sort") String sort);


    /**
     * 
     * Returns the list of Account instances matching the search criteria.
     * Note, this is equivalent to the other <code>dbTellerDbAccountControllerSearchAccountsByQueryFilters</code> method,
     * but with the query parameters collected into a single Map parameter. This
     * is convenient for services with optional query parameters, especially when
     * used with the {@link DbTellerDbAccountControllerSearchAccountsByQueryFiltersQueryParams} class that allows for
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
    @RequestLine("POST /teller_db/Account/search?page={page}&size={size}&sort={sort}")
    @Headers({
    "Content-Type: */*",
    "Accept: */*",    })
    Page dbTellerDbAccountControllerSearchAccountsByQueryFilters
    (List<QueryFilter> body, @QueryMap(encoded=true)
    MultiValueMap<String, String> queryParams);

}
