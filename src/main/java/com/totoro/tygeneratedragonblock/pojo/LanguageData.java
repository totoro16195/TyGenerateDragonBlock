package com.totoro.tygeneratedragonblock.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LanguageData {
    private Msg msg;
    private Gui gui;


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public class Msg {
        private String noPermission;
    }

    @Data
    @NoArgsConstructor
    public class Gui {
    }
}
