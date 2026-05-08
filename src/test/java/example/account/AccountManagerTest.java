package example.account;

import  org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class AccountManagerTest {

@Test
    void givenValidDepositValue_whenDeposit_thenBalanceIncremented(){
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(0);

        // Act
        am.deposit(c,100);

        // Assert
       Assertions.assertThat(c.getBalance()).isEqualTo(100);


    }

    @Test
    void givenCustomerWithSufficientBalance_whenWithdraw_thenReturnSuccess(){
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(150);

        // Act
        String result = am.withdraw(c,100);

        // Assert
        Assertions.assertThat(c.getBalance()).isEqualTo(50);
        Assertions.assertThat(result).isEqualTo("success");


    }



    @Test
    void givenUnallowedCreditCustomer_whenWithdraw_thenFail(){
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(200);
        c.setCreditAllowed(false);

        // Act
        String result = am.withdraw(c,300);

        // Assert
        Assertions.assertThat(result).isEqualTo("insufficient account balance");
        Assertions.assertThat(c.getBalance()).isEqualTo(200);



    }

    @Test
    void givenAllowedCreditCustomerAndNotVip_whenWithdraw_thenFail(){
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(1000);
        c.setCreditAllowed(true);

        c.setVip(false);

        // Act
        String result = am.withdraw(c,3000);

        // Assert
        Assertions.assertThat(result).isEqualTo("maximum credit exceeded");
        Assertions.assertThat(c.getBalance()).isEqualTo(1000);



    }

    @Test
    void givenAllowedCreditVipCustomerWithInsufficientBalance_whenWithdraw_thenSuccess(){
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(1000);
        c.setCreditAllowed(true);

        c.setVip(true);

        // Act
        String result = am.withdraw(c,3000);

        // Assert
        Assertions.assertThat(result).isEqualTo("success");
        Assertions.assertThat(c.getBalance()).isEqualTo(-2000);



    }
    @Test
    void givenAllowedCreditVipCustomerWithSufficientBalance_whenWithdraw_thenSuccess(){
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(1000);
        c.setCreditAllowed(true);

        c.setVip(true);

        // Act
        String result = am.withdraw(c,500);

        // Assert
        Assertions.assertThat(result).isEqualTo("success");
        Assertions.assertThat(c.getBalance()).isEqualTo(500);



    }
    @Test
    void givenAllowedCreditNonVipCustomerWithinLimit_whenWithdraw_thenSuccess() {
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(100);
        c.setCreditAllowed(true);
        c.setVip(false);


        String result = am.withdraw(c, 500);

        // Assert
        Assertions.assertThat(result).isEqualTo("success");
        Assertions.assertThat(c.getBalance()).isEqualTo(-400);
    }



}
