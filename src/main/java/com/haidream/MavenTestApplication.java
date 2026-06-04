package com.haidream;

import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.Map;

public class MavenTestApplication {

    public static void main(String[] args) {

        System.out.println("==================================");
        MavenTestApplication.printBootstrapConfiguration();
        System.out.println("==================================");
        System.out.println("项目运行成功");
        System.out.println("==================================");

    }

    private static void printBootstrapConfiguration() {

        try (InputStream is = MavenTestApplication.class.getClassLoader().getResourceAsStream("bootstrap.yml")) {

            Yaml yaml = new Yaml();
            Map<String, Object> map = yaml.load(is);
            Map<String, Object> server = (Map<String, Object>) map.get("server");
            String port = String.valueOf(server.get("port"));
            System.out.println("配置文件读取：服务端口：" + port);

            Map<String, Object> spring = (Map<String, Object>) map.get("spring");
            Map<String, Object> datasource = (Map<String, Object>) spring.get("datasource");
            String url = String.valueOf(datasource.get("url"));
            String username = String.valueOf(datasource.get("username"));
            String password = String.valueOf(datasource.get("password"));
            System.out.println("配置文件读取：数据源地址：" + url);
            System.out.println("配置文件读取：数据源用户：" + username);
            System.out.println("配置文件读取：数据源密码：" + password);

            Map<String, Object> logging = (Map<String, Object>) map.get("logging");
            Map<String, Object> level = (Map<String, Object>) logging.get("level");
            String root = String.valueOf(level.get("root"));
            System.out.println("配置文件读取：日志级别：" + root);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}
