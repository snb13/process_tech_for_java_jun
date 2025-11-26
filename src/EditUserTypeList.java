public class EditUserTypeList {
    public String getTemplateValue(String value) {
        if (value == null) {
            return "";
        }

        return value.replace("\\n", "")
                .replace("\\r", "")
                .replace("\"", "'")
                .replace("[]", "{}")
                .replace("\\", "")
                .replace("\n", "")
                .replace("\r", "");
    }
}
}
