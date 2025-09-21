# GitLab CI Pipeline Generation Agent - MVP

An AI-powered agent that automatically generates context-aware `.gitlab-ci.yml` files for developers by analyzing their project workspace and applying organizational policies using a Retrieval-Augmented Generation (RAG) architecture.

## Architecture

This MVP implements a sophisticated CI/CD pipeline generation system using the following components:

### AWS Bedrock Integration
- **Large Language Model**: Utilizes AWS Bedrock's Claude Sonnet for intelligent pipeline generation
- **AI-Powered Analysis**: Leverages advanced language models to understand project context and generate compliant CI/CD configurations
- **Mock Implementation**: For MVP purposes, includes a `MockBedrockClient` that simulates real AWS Bedrock API calls for development and testing

### RAG (Retrieval-Augmented Generation) Approach
- **Knowledge Base**: Maintains a structured repository of organizational policies and CI/CD templates
- **Context Retrieval**: Dynamically retrieves relevant policies and templates based on detected project type
- **Enhanced Generation**: Combines retrieved knowledge with project analysis to generate contextually appropriate pipelines

### Python-Based Orchestrator
- **Project Analysis**: Automatically detects project type (Python Flask, Java Spring Boot) by examining project files
- **Policy Enforcement**: Ensures all generated pipelines comply with organizational security and deployment policies
- **Template Integration**: Uses proven CI/CD templates as foundation for generated configurations

## How It Works

The agent follows a systematic approach to generate GitLab CI pipelines:

### Step 1: Project Analysis
1. **Workspace Scanning**: Analyzes the developer's project directory structure
2. **Technology Detection**: Identifies project type by examining key files:
   - `requirements.txt` → Python Flask application
   - `pom.xml` → Java Spring Boot application
3. **File Inventory**: Creates a comprehensive list of project files for context

### Step 2: Knowledge Base Retrieval
1. **Policy Retrieval**: Loads organizational policies from `knowledge_base/policies/org_policies.md`
2. **Template Selection**: Selects appropriate CI/CD template based on detected project type
3. **Context Aggregation**: Combines policies, templates, and project information

### Step 3: AI-Powered Generation
1. **Prompt Construction**: Creates a structured prompt with XML-like tags for clear context separation
2. **LLM Invocation**: Sends prompt to AWS Bedrock (Claude Sonnet) via the Bedrock client
3. **Response Processing**: Parses and validates the AI-generated GitLab CI configuration

### Step 4: File Generation
1. **YAML Creation**: Writes the generated configuration to `.gitlab-ci.yml` in the project directory
2. **Validation**: Ensures the generated file follows GitLab CI syntax and organizational requirements
3. **Feedback**: Provides console output showing the generation process and results

## How to Run the MVP

### Prerequisites
- Python 3.8 or higher
- pip package manager

### Environment Setup

1. **Clone or download** the project to your local machine

2. **Navigate** to the project directory:
   ```bash
   cd ci-pipeline-agent-mvp
   ```

3. **Install dependencies**:
   ```bash
   pip install -r requirements.txt
   ```

### Running the Agent

The agent accepts a `--path` argument pointing to the target project directory.

#### Test with Python Flask Sample Project:
```bash
python src/agent.py --path sample_projects/python_flask_app
```

#### Test with Java Spring Boot Sample Project:
```bash
python src/agent.py --path sample_projects/java_springboot_app
```

#### Test with Your Own Project:
```bash
python src/agent.py --path /path/to/your/project
```

### Expected Output

When running successfully, the agent will:

1. **Display Analysis Results**: Show detected project type and file inventory
2. **Show Knowledge Retrieval**: Display loaded policies and selected template
3. **Print Generated Pipeline**: Output the complete `.gitlab-ci.yml` content to console
4. **Create Pipeline File**: Write the `.gitlab-ci.yml` file to the target project directory
5. **Confirm Success**: Display completion message with file location

### Sample Output Format:
```
Analyzing project at: sample_projects/python_flask_app
Detected project type: python_flask
Retrieved organizational policies and templates
Generating pipeline configuration...

Generated .gitlab-ci.yml:
[Pipeline content displayed here]

Success! Generated .gitlab-ci.yml saved to: sample_projects/python_flask_app/.gitlab-ci.yml
```

## Project Structure

```
ci-pipeline-agent-mvp/
├── README.md                          # This file
├── requirements.txt                   # Python dependencies
├── .gitignore                        # Git ignore patterns
├── src/
│   ├── __init__.py                   # Package initialization
│   └── agent.py                      # Main agent logic
├── knowledge_base/
│   ├── policies/
│   │   └── org_policies.md           # Organizational CI/CD policies
│   └── templates/
│       ├── python_flask_container.yml    # Python template
│       └── java_springboot_container.yml # Java template
└── sample_projects/
    ├── python_flask_app/             # Sample Python project
    │   ├── app.py
    │   ├── requirements.txt
    │   └── Dockerfile
    └── java_springboot_app/          # Sample Java project
        ├── pom.xml
        ├── Dockerfile
        └── src/main/java/com/example/demo/
            └── DemoApplication.java
```

## Key Features

- **Zero Configuration**: Works out of the box with sample projects
- **Policy Compliance**: Automatically enforces organizational security and deployment standards
- **Technology Agnostic**: Easily extensible to support additional project types
- **Mock Implementation**: Runs without requiring actual AWS credentials for development
- **Comprehensive Templates**: Includes battle-tested CI/CD patterns for common frameworks