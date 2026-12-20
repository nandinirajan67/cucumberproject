Feature: Naukri Web Application Testing


  Scenario : Succesfull login with valid Credentials
    Given User must launch the browser
    When user must enter the valid username "nandinireji2010@gmail.com" in the username field
    And user must enter the valid password "Hardhini@17" in the password field
    And user must click the login button
    Then user should be able to login successfully and navigate to the homepage "Hardhini"


      Scenario: Profile update page with valid credentials
        Given user must click the Complete Profile button in the homepage
        When user we will be directed to the "https://www.naukri.com/mnjuser/profile" profilepage
        Then user should be able to view the profile page




          Scenario : Resume uploadpage with valid credentials
            Given user must click the upload resume button
            When  user will be navigated to the file explorer page
            And user should be able to select the resume folder goven path
            And user should be able to click open option
            Then user should be able to view the success message after uploading the resume



            Scenario: Resume headlinepage page with valid text
              Given user should be able to click the edit option
              And user should mention the headline of the resume
              And user should be able to click the save button
              Then user should be able to view the success message after updating the headline
