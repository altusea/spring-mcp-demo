package moe.cafe.llm;

import io.github.cdimascio.dotenv.Dotenv;

public class Helper {

    public static String getDeepseekKey() {
        Dotenv dotenv = Dotenv.load();
        return dotenv.get("DEEPSEEK_API_KEY");
    }
}
