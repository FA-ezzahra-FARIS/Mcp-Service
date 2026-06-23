package com.example.mcpservice.tools;

import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class McpTools {
    @McpTool(name = "getEmployee", description = "get  information about given employee ")
    public Employee getEmployee(@McpArg(description = "the employee name") String name) {
        return new Employee(name, "test", 23);
    }

    @McpTool(name = "getListEmployees", description = "get list of employees")
    public List<Employee> getEmployees() {
        return List.of(new Employee("tayna", "tayna", 23),
                new Employee("david", "bernard", 40));
    }

    record Employee(String userName , String lastName , int age ) {
    }
}
