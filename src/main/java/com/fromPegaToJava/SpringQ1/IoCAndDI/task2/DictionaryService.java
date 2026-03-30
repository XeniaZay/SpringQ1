package com.fromPegaToJava.SpringQ1.IoCAndDI.task2;

import org.springframework.stereotype.Service;

@Service
public class DictionaryService {
    private final ReferenceDictionary dictionary;

    public DictionaryService(ReferenceDictionary dictionary){
        this.dictionary = dictionary;
    }

    public String getDictStatus(String code) {
        return dictionary.getStatus(code);
    }
}
