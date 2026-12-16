package Practice;

public class PostgresAccountRepository implements AccountRepository{
    private String userName;
    private String password;
    private String url;

    public PostgresAccountRepository(String userName,String password,String url){
        this.userName = userName;
        this.password = password;
        this.url = url;
    }
    
}
