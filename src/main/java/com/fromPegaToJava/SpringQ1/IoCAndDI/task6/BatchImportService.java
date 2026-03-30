package com.fromPegaToJava.SpringQ1.IoCAndDI.task6;

import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public abstract class BatchImportService {

    public List<List<String>> importRows(List<String> rows) {
        List<List<String>> result = new ArrayList<>();
        for (String row : rows) {
            RowTask task = newRowTask();
            addOperations(task,row);
            result.add(task.steps());
        }
        return result;
    }

    private ApplicationContext context;

    private void addOperations(RowTask task,String row){
        task.addStep("start:" + row);
        task.addStep("validate:" + row);
        task.addStep("save:" + row);
    }

    @Lookup
    protected abstract RowTask newRowTask();
}
