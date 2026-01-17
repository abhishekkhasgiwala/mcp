package org.example.tools;

import org.example.repository.ActivitiCaseRepository;
import org.springframework.stereotype.Component;

@Component
public class GetCaseSummaryTool implements McpTool {

        private final ActivitiCaseRepository repository;

        public GetCaseSummaryTool(ActivitiCaseRepository repository) {
            this.repository = repository;
        }

        @Override
        public String name() {
            return "get_case_summary";
        }

        @Override
        public Object execute(String payload) {
            return repository.findCaseSummary(payload);
        }
}