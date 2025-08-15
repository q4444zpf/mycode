
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.core.exceptions.MybatisPlusException;
import com.baomidou.mybatisplus.core.toolkit.StringPool;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.generator.AutoGenerator;
import com.baomidou.mybatisplus.generator.InjectionConfig;
import com.baomidou.mybatisplus.generator.config.DataSourceConfig;
import com.baomidou.mybatisplus.generator.config.FileOutConfig;
import com.baomidou.mybatisplus.generator.config.GlobalConfig;
import com.baomidou.mybatisplus.generator.config.PackageConfig;
import com.baomidou.mybatisplus.generator.config.StrategyConfig;
import com.baomidou.mybatisplus.generator.config.TemplateConfig;
import com.baomidou.mybatisplus.generator.config.po.TableInfo;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;


/**
 * <p>
 * mysql 代码生成器演示例子
 * </p>
 *
 * @author jobob
 * @since 2018-09-12
 */
public class MysqlGenerator {

    public static void main(String[] args) {

        //多个表生成，填写多个数据库表
        String[] tableList = {
               "sys_updatesys"

       };


        String dbUrl = "jdbc:mysql://117.50.57.6:3306/shiyan_jiangxi?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai";
        String userName = "root";
        String password = "HbSd123*#0+";
//        String dbUrl = "jdbc:mysql://59.110.169.12:3306/eguarantee?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai";
//        String userName = "root";
//        String password = "HbSd123#*0.";
        String driverName = "com.mysql.cj.jdbc.Driver";

        for (int i = 0; i < tableList.length; i++) {
            String input_table_name = tableList[i];


            // 代码生成器
            AutoGenerator mpg = new AutoGenerator();

            // 全局配置
            GlobalConfig gc = new GlobalConfig();
            String projectPath = System.getProperty("user.dir");
            gc.setOutputDir(projectPath + "/src/main/resources/code/");
            gc.setAuthor("jddkz");
            gc.setOpen(false);
            gc.setSwagger2(true);
            gc.setIdType(IdType.ID_WORKER_STR);
            gc.setDateType(DateType.ONLY_DATE);
            mpg.setGlobalConfig(gc);

            // 数据源配置
            //        DataSourceConfig dsc = new DataSourceConfig();
            //        dsc.setUrl("jdbc:sqlserver://59.111.58.113:1433; DatabaseName=pcmis");
            //        dsc.setDriverName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //        dsc.setUsername("sa");
            //        dsc.setPassword("HbSd123*#0");
            //        mpg.setDataSource(dsc);

            DataSourceConfig dsc = new DataSourceConfig();
            dsc.setUrl(dbUrl);
            dsc.setDriverName(driverName);
            dsc.setUsername(userName);
            dsc.setPassword(password);
            mpg.setDataSource(dsc);
            int index = input_table_name.indexOf("_");
//        String[] input_table_name_Array
            String moduleName = input_table_name.substring(0, index);
            String tableName = input_table_name.substring(index + 1);
            // 包配置
            PackageConfig pc = new PackageConfig();
            pc.setModuleName(moduleName);
            pc.setParent("com.hbsd._3dsy");
            mpg.setPackageInfo(pc);

            // 自定义配置
            InjectionConfig cfg = new InjectionConfig() {
                @Override
                public void initMap() {
                    // to do nothing
                }
            };
            List<FileOutConfig> focList = new ArrayList<>();
            focList.add(new FileOutConfig("/templates/mapper.xml.ftl") {
                @Override
                public String outputFile(TableInfo tableInfo) {
                    //
                    // 自定义输入文件名称
                    return projectPath + "/src/main/resources/code/mapper/" + pc.getModuleName()
                            + "/" + tableInfo.getEntityName() + "Mapper" + StringPool.DOT_XML;
                }
            });
            cfg.setFileOutConfigList(focList);
            mpg.setCfg(cfg);
            mpg.setTemplate(new TemplateConfig().setXml(null));

            // 策略配置
            StrategyConfig strategy = new StrategyConfig();
            strategy.setNaming(NamingStrategy.underline_to_camel);
            strategy.setColumnNaming(NamingStrategy.underline_to_camel);
            strategy.setSuperEntityClass("com.hbsd._3dsy.common.BaseEntity");
            strategy.setEntityLombokModel(true);
//        strategy.setSuperControllerClass("com.hbsd.nybz.common.BaseController");
            strategy.setInclude(input_table_name);
            strategy.setControllerMappingHyphenStyle(true);
            strategy.setTablePrefix(pc.getModuleName() + "_");
            strategy.setLogicDeleteFieldName("deleted");
            strategy.setEntityBuilderModel(true);
            strategy.setRestControllerStyle(true);
            strategy.setSuperEntityColumns(new String[]{"id", "create_user", "create_time", "deleted", "remark"});
//        strategy.setEntityTableFieldAnnotationEnable(true);
            mpg.setStrategy(strategy);
            // 选择 freemarker 引擎需要指定如下加，注意 pom 依赖必须有！
            mpg.setTemplateEngine(new FreemarkerTemplateEngine());
            mpg.execute();
        }
        System.out.println("生成完成！");
    }
}
