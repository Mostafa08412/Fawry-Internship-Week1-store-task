package example.store;
import example.account.AccountManager;
import example.account.Customer;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;


import static org.mockito.Mockito.*;


public class StoreTest {

    @Test void givenSuccessfulWithdrawal_whenBuyProduct_thenProductQuantityShouldDecrement() {

        //Arrange
        AccountManager accountManagerMock = mock(AccountManager.class);

        when(
                accountManagerMock
                        .withdraw(
                        any(Customer.class),
                        anyInt())
        ).thenReturn("success");

        Store store = new StoreImpl(accountManagerMock);

        Product p1 = new Product();
        p1.setQuantity(10);

        Customer c1 = new Customer();

        //Act
        store.buy(p1,c1);

        //Assert
        Assertions.assertThat(p1.getQuantity()).isEqualTo(9);



    }
    @Test void givenInsufficientFunds_whenCustomerBuysProduct_thenExceptionIsThrown() {
        //Arrange
        AccountManager accountManagerMock = mock(AccountManager.class);

        when(
                accountManagerMock
                        .withdraw(
                                any(Customer.class),
                                anyInt())
        ).thenReturn("failure");

        Store store = new StoreImpl(accountManagerMock);

        Product p1 = new Product();
        p1.setQuantity(10);

        Customer c1 = new Customer();


        //Assert
        Assertions.assertThatThrownBy(
                ()->
                    {
                    store.buy(p1,c1);
                    }
                ).isInstanceOf(RuntimeException.class);



    }

    @Test void givenProductIsOutOfStock_whenBuyProduct_thenShouldThrowRuntimeException() {
        //Arrange
        AccountManager accountManagerMock = mock(AccountManager.class);


        Store store = new StoreImpl(accountManagerMock);

        Product p1 = new Product();
        p1.setQuantity(0);

        Customer c1 = new Customer();


        //Assert
        Assertions.assertThatThrownBy(()->{store.buy(p1,c1);})
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Product out of stock");



    }
}
