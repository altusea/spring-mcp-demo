package moe.cafe.llm;

import io.github.cdimascio.dotenv.Dotenv;

public class Helper {

    public static String getDeepseekKey() {
        Dotenv dotenv = Dotenv.configure()
                // 使用用户家目录
                .directory(System.getProperty("user.home"))
                .load();
        return dotenv.get("DEEPSEEK_API_KEY");
    }

    public static void main(String[] args) {
        System.out.println(getDeepseekKey());
    }
}
