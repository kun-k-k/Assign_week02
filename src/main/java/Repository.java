import java.util.List;

public interface Repository {

    public List<String> viewHome();

    public void create(Domain domain);

    public Long select(String name);

    public void autoBackUp();

}
