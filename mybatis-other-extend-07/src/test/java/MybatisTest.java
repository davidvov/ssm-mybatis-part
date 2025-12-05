import com.atguigu.mapper.EmployeeMapper;
import com.atguigu.pojo.Employee;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 *
 *
 * @author zlt
 * @date 2025-12-03
 */
public class MybatisTest {
    private SqlSession sqlSession;

    @BeforeEach
    public void before() throws IOException {
        InputStream resourceAsStream = Resources.getResourceAsStream("mybatis-config.xml");
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(resourceAsStream);
        sqlSession = sqlSessionFactory.openSession(true);
    }

    //使用分页插件
    @Test
    public void test_01(){
        EmployeeMapper mapper = sqlSession.getMapper(EmployeeMapper.class);
        //调用之前，现设置分页数据（当前是第几页，每一页显示多少个）

        PageHelper.startPage(2,2);

        //TODO：注意，不能将两条查询语句放到一个分页区，即从pagehelper到pageInfo
        List<Employee> list = mapper.queryAll();

        //将查询数据封装到一个PageInfo的分页实体类（一共有多少页，一共有多少条等等）
        PageInfo<Employee> pageInfo = new PageInfo<>(list);

        //pageInfo获取分页的数据
        //当前页的数据
        List<Employee> list1 = pageInfo.getList();
        System.out.println("list1 = " + list1);
        //获取总页数
        int pages = pageInfo.getPages();
        System.out.println("pages = " + pages);
        //获取总条数
        long total = pageInfo.getTotal();
        System.out.println("total = " + total);
        int pageNum = pageInfo.getPageNum();
        System.out.println("pageNum = " + pageNum);
    }

    @AfterEach
    public void clean(){ sqlSession.close(); }
}
