Feature: Validation of AuditActions for Active policy

  Scenario: Active Policy_Add new Audit record
    Given COMMON: I Activate the Policy with below conditions:
      | LOCATION | POLICYTYPE | PAYMENTTYPE | CARRIERNAME  | MODULE       | EFFECTIVEDATE                   | EXPIRATIONDATE                  |
      | Single   | WC         | PBP        | The Hartford | AuditPolicy | <ADDTOCURRENTDATE 0,-15,0> | <ADDTOCURRENTDATE 0,-15,1> |

    And COMMON: I wait for "60" seconds
    And ISLOGIN: I visit the ISAPP website sign-in Page
    And COMMON: I wait for "10" seconds
    And ISLOGIN: I login to ISAPP with valid credentials
    Then I search with PolicyNumber
    And I Click on ClientName
    And Audit: Navigate to P&C tab
    And Audit: Select any of active queue card
    And Audit: Check that Audit accordion is available
    And Audit: Add Audit record
