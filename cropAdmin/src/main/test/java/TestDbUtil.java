import com.aiCh.dao.ClassesDao;
import com.aiCh.dao.SchoolsDao;
import com.aiCh.dao.TeacherDao;
import com.aiCh.po.courseScheduling.Classes;
import com.aiCh.po.courseScheduling.Schools;
import com.aiCh.service.SchoolService;
import org.junit.Test;

import java.util.ArrayList;

public class TestDbUtil {
    @Test
    public void tdb(){
        TeacherDao.insert("mmm",50,33);
    }

    @Test
    public void clsT(){
        ArrayList<Classes> al= ClassesDao.getClassesBy("name","中文课堂");
        for(Classes c:al){
            System.out.println(c);
        }
    }
}
