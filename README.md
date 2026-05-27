# JavaRepoWiki

> Generate Markdown Wiki and AGENTS.md for Java / Spring Boot projects.

JavaRepoWiki is a lightweight documentation generator for Java / Spring Boot projects.  
It scans project source code, Maven configuration, YAML files and Spring MVC controllers, then generates Markdown Wiki documents and `AGENTS.md` for AI coding assistants such as Codex, Cursor and Claude Code.

中文简介：  
JavaRepoWiki 是一个面向 Java / Spring Boot 项目的智能文档生成工具。它可以扫描项目结构、Controller 接口、配置文件和 Maven 项目结构，自动生成项目 Wiki 文档和适合 AI 编程助手读取的 `AGENTS.md`。

---

## Current Status

The project is currently in **MVP / Preview** stage.

Implemented features:

- Maven multi-module project skeleton
- CLI command entry based on `ScanCommand`
- Read-only project scanner
- Scan `pom.xml`, Java source files, XML files and YAML files
- Sensitive YAML key masking
  - `password`
  - `secret`
  - `token`
  - `accessKey`
- Spring Controller analyzer
  - `@RestController`
  - `@RequestMapping`
  - `@GetMapping`
  - `@PostMapping`
- Basic project knowledge model
  - `ProjectKnowledgeModel`
  - `ApiEndpointInfo`
- Markdown API document generator
- `AGENTS.md` generator
- Example Spring Boot project

Not implemented yet:

- Entity analyzer
- Mapper analyzer
- MyBatis XML analyzer
- Mermaid diagram generator
- LLM enhancer

---

## Why JavaRepoWiki?

When developers take over a legacy Java / Spring Boot project, they often need to understand:

- What modules does this project contain?
- What APIs does it provide?
- Where are the controllers, services and mappers?
- What configuration items are used?
- How should an AI coding assistant understand this repository?

JavaRepoWiki aims to solve this problem by generating project documentation automatically.

It is designed for:

- Java developers
- Spring Boot / Spring Cloud projects
- Legacy project onboarding
- Internal project handover
- AI-assisted coding workflows
- Codex / Cursor / Claude Code project context generation

---

## Architecture

```mermaid
flowchart TB
    A["Java / Spring Boot Project"] --> B["Project Scanner"]

    B --> C["Source Code Scanner"]
    B --> D["Config Scanner"]
    B --> E["Maven Scanner"]

    C --> F["Spring Controller Analyzer"]
    D --> G["YAML Sensitive Key Masker"]
    E --> H["Project Structure Analyzer"]

    F --> I["Project Knowledge Model"]
    G --> I
    H --> I

    I --> J["Markdown Renderer"]
    I --> K["AGENTS.md Renderer"]

    J --> L["Wiki Documents"]
    K --> M["AGENTS.md"]
```

---

## Module Structure

```text
java-repo-wiki
├─ pom.xml
├─ java-repo-wiki-core
│  ├─ project scanner
│  ├─ knowledge model
│  └─ common core interfaces
│
├─ java-repo-wiki-analyzer-spring
│  └─ Spring MVC Controller analyzer
│
├─ java-repo-wiki-analyzer-mybatis
│  └─ Reserved module for Mapper / MyBatis XML analysis
│
├─ java-repo-wiki-renderer
│  ├─ Markdown renderer
│  └─ AGENTS.md renderer
│
├─ java-repo-wiki-cli
│  └─ CLI entry point
│
└─ examples
   └─ simple-spring-demo
      └─ demo Spring Boot project
```

---

## Quick Start

### 1. Clone the repository

```bash
git clone https://github.com/your-username/java-repo-wiki.git
cd java-repo-wiki
```

### 2. Build the project

```bash
mvn clean install -DskipTests
```

### 3. Run scanner on the example project

```bash
java -jar java-repo-wiki-cli/target/java-repo-wiki-cli-*.jar scan examples/simple-spring-demo
```

After running the command, generated documents will be placed under:

```text
examples/simple-spring-demo/docs/
├─ 04-接口清单.md
└─ AGENTS.md
```

---

## Example Output

### API Documentation

Example generated API list:

| Method | Path | Controller | Handler Method |
|---|---|---|---|
| GET | `/api/users` | UserController | list |
| POST | `/api/users/create` | UserController | create |

---

## Generated Documents

Current MVP version generates:

```text
docs/
├─ 04-接口清单.md
└─ AGENTS.md
```

Planned documents:

```text
docs/
├─ 01-项目总览.md
├─ 02-技术栈识别.md
├─ 03-模块结构.md
├─ 04-接口清单.md
├─ 05-实体类说明.md
├─ 06-Mapper说明.md
├─ 07-Service调用关系.md
├─ 08-配置文件说明.md
├─ 09-定时任务说明.md
├─ 10-消息队列说明.md
└─ AGENTS.md
```

---

## AGENTS.md Support

JavaRepoWiki can generate `AGENTS.md` for AI coding assistants.

The generated `AGENTS.md` is designed to help tools such as Codex, Cursor and Claude Code understand:

- Project overview
- Main modules
- API entry points
- Development constraints
- Recommended reading order
- Important source directories

This makes it easier for AI coding agents to work with large Java repositories.

---

## Security

JavaRepoWiki follows a read-only scanning strategy.

It does not modify the scanned project source code.

Sensitive YAML keys are masked when generating documents, including:

```text
password
secret
token
accessKey
```

Example:

```yaml
spring:
  datasource:
    username: root
    password: ******
```

---

## Tech Stack

- Java 17
- Maven multi-module
- Picocli
- JavaParser
- SnakeYAML
- Markdown
- Mermaid planned
- LLM enhancer planned

---

## Roadmap

### MVP

- [x] Maven multi-module skeleton
- [x] CLI command entry
- [x] Project scanner
- [x] YAML sensitive key masking
- [x] Spring Controller analyzer
- [x] Markdown API document generator
- [x] AGENTS.md generator
- [x] Example Spring Boot project

### Next Version

- [ ] Entity analyzer
- [ ] Mapper interface analyzer
- [ ] MyBatis XML analyzer
- [ ] Maven dependency technology stack analyzer
- [ ] Mermaid module dependency diagram
- [ ] More complete project overview document
- [ ] Unit tests for analyzers
- [ ] GitHub Actions build workflow

### Future

- [ ] Service dependency analysis
- [ ] Scheduled job analyzer
- [ ] RabbitMQ / Kafka listener analyzer
- [ ] Redis usage analyzer
- [ ] LLM summary enhancer
- [ ] Web UI
- [ ] VS Code plugin
- [ ] MCP server
- [ ] GitHub Action integration

---

## Example Use Cases

JavaRepoWiki can be used for:

- Generating project handover documents
- Creating API overview documents
- Helping new developers understand old projects
- Preparing technical documentation for internal systems
- Generating context files for AI coding assistants
- Improving maintainability of Java enterprise projects

---

## Development

Build:

```bash
mvn clean compile
```

Install:

```bash
mvn clean install -DskipTests
```

Run example:

```bash
java -jar java-repo-wiki-cli/target/java-repo-wiki-cli-*.jar scan examples/simple-spring-demo
```

---

## Contributing

Contributions are welcome.

Planned contribution directions:

- Add more Spring annotation support
- Improve Controller path parsing
- Add Entity analyzer
- Add Mapper XML analyzer
- Add Mermaid diagram generation
- Improve generated document templates
- Add more example projects

---

## License

This project is licensed under the MIT License.

---

## Project Goal

JavaRepoWiki is not just a documentation generator.

It aims to become a Java project understanding tool for the AI coding era.

The long-term goal is to help developers and AI coding agents quickly understand Java / Spring Boot repositories through automatically generated Wiki documents, architecture diagrams and `AGENTS.md`.
