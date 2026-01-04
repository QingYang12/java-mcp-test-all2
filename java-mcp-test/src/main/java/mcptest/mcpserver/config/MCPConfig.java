package mcptest.mcpserver.config;

import mcptest.mcpserver.server.NewsMcpService;
import mcptest.mcpserver.server.RulesMcpService;
import mcptest.mcpserver.server.SmdMcpService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class McpConfig {
    private static final Logger log = LoggerFactory.getLogger(McpConfig.class);

    @Bean
    public ToolCallbackProvider smdToolCallbackProvider(SmdMcpService smdMcpService, NewsMcpService newsMcpService, RulesMcpService rulesMcpService) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(smdMcpService, newsMcpService,rulesMcpService)
                .build();
    };
}
