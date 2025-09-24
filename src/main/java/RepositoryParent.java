import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RepositoryParent implements Repository, Runnable{


    //db리스트 제네릭도 Domain으로 추상화
    private List<Domain> dbList = new ArrayList<>();
    private List<Domain> BackUpList = new ArrayList<>();


    public List<String> viewHome(){

        Iterator<Domain> dbListItr = this.dbList.iterator();
        List<String> showList = new ArrayList<>();

        while(dbListItr.hasNext()){
            showList.add(dbListItr.next().getName());
        }

        return showList;
    }

    public void create(Domain domain){
        this.dbList.add(domain);
        //System.out.println("par도메인 저장됨: "+domain);
    }

    public Long select(String name){

        Iterator<Domain> dbListItr = this.dbList.iterator();
        Long parIdGotten = 0L;

        while(dbListItr.hasNext()){
            Domain itrDomain = dbListItr.next();
            if(itrDomain.getName().equals(name)){
                parIdGotten = itrDomain.getId();
                //System.out.println("parIdGotten: "+parIdGotten+"+"+itrDomain.getName());

            }
        }
        return parIdGotten;
    }

    public void run(){

        while(true) {

            if (main.controllerStateIndex == 10) {


                Iterator<Domain> dbListItr = this.dbList.iterator();
                List<Domain> BackUpList = new ArrayList<>();

                while (dbListItr.hasNext()) {
                    BackUpList.add(dbListItr.next());
                }

                System.out.println("목표 - 자동백업 완료: " + BackUpList);


                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    System.out.println("자동저장 실패");
                    break;
                }
                //repository.autoBackUp();



            }
        }
    }

    public void autoBackUp(){

        Iterator<Domain> dbListItr = this.dbList.iterator();
        List<Domain> BackUpList = new ArrayList<>();

        while(dbListItr.hasNext()){
            BackUpList.add(dbListItr.next());
        }

        System.out.println("parent자동백업 완료: "+BackUpList);

    }



}
