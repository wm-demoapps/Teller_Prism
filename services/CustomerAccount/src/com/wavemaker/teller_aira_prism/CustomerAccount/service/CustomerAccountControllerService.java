package com.wavemaker.teller_aira_prism.CustomerAccount.service;


import com.wavemaker.teller_aira_prism.CustomerAccount.model.*;
import com.wavemaker.teller_aira_prism.CustomerAccount.model.CustomerAccountDTO;
import com.wavemaker.teller_aira_prism.CustomerAccount.model.CustomerSearchDTO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.lang.Object;
import org.springframework.util.MultiValueMap;
import feign.*;

public interface CustomerAccountControllerService {

  /**
   * 
   * 
    * @param body  (required)
   * @return List&lt;CustomerAccountDTO&gt;
   */
  @RequestLine("POST /customerAccount/details")
  @Headers({
    "Content-Type: */*",
    "Accept: */*",  })
  List<CustomerAccountDTO> customerAccountControllerGetDetails(CustomerSearchDTO body);

}
