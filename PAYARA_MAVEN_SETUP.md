# Payara Server Maven Plugin Setup

## Overview

This project has been configured with multiple Maven plugins for server deployment:

1. **Cargo Maven Plugin** (✅ Active) - For Payara Server deployment
2. **Tomcat Maven Plugin** (✅ Active) - For Tomcat deployment
3. **Official Payara Server Maven Plugin** (🔄 Ready but commented) - Latest features when available

## Current Working Plugins

### 1. Cargo Maven Plugin (Payara Server)

**Commands available:**
```bash
mvn cargo:deploy          # Deploy WAR to Payara
mvn cargo:undeploy        # Remove application from Payara  
mvn cargo:redeploy        # Undeploy and deploy again
mvn cargo:start           # Start Payara server
mvn cargo:stop            # Stop Payara server
mvn cargo:run             # Start server and wait (CTRL+C to stop)
```

**Configuration details:**
- Uses existing Payara domain (`domain1`)
- Admin port: 4848
- HTTP port: 8080
- Admin credentials: admin/admin
- Container ID: `glassfish6x` (compatible with Payara)

### 2. Tomcat Maven Plugin

**Commands available:**
```bash
mvn tomcat7:deploy        # Deploy to Tomcat
mvn tomcat7:undeploy      # Undeploy from Tomcat
mvn tomcat7:redeploy      # Redeploy application
mvn tomcat7:run           # Run embedded Tomcat
```

**Configuration details:**
- Manager URL: http://localhost:8080/manager/text
- Context path: `/segundoEjemplo`
- Server ID: `tomcat-local` (configured in Maven settings.xml)

## Official Payara Server Maven Plugin

### Current Status
The official `fish.payara.maven.plugins:payara-server-maven-plugin` is currently **commented out** in the `pom.xml` because:

- It's not available in Maven Central Repository
- May require Payara Enterprise subscription
- Might need specific repository configuration

### Features (when available)
Based on the official documentation, this plugin offers:

#### Development Mode
```bash
mvn payara-server:dev     # Start with all development features enabled
```

Features enabled in dev mode:
- ✨ **Auto Deploy**: Automatic compilation and deployment on file changes
- 🔄 **Live Reload**: Automatic browser refresh after deployment
- 💾 **Keep State**: Persistent session state across deployments
- 📝 **Trim Log**: Improved log readability
- 🚀 **Hot Deploy**: Fast redeployment
- 📁 **Exploded**: Deploy as unpacked WAR

#### Standard Mode
```bash
mvn payara-server:start   # Start Payara Server
```

#### Interactive CLI
The plugin provides an interactive CLI with commands:
- `asadmin <command>` - Execute asadmin commands
- `deploy` - Deploy current application
- `undeploy` - Undeploy current application
- `exit` - Exit and stop server

#### AI Agent (Experimental)
- Natural language queries for server management
- Automatic command generation
- Server diagnostics and troubleshooting

### How to Enable

When the plugin becomes available in your environment:

1. **Uncomment the plugin** in `pom.xml` (lines ~107-130)
2. **Add repository** if needed:
   ```xml
   <repositories>
       <repository>
           <id>payara-enterprise</id>
           <url>https://nexus.payara.fish/repository/payara-enterprise</url>
       </repository>
   </repositories>
   ```
3. **Set version** property:
   ```xml
   <payara.server.maven.plugin.version>1.1.0</payara.server.maven.plugin.version>
   ```

## Configuration

### Current Properties
```xml
<payara.home>D:/devtools/payara5</payara.home>
<payara.domainName>domain1</payara.domainName>
<context.root>segundoEjemplo</context.root>
```

### Payara Server Plugin Configuration (when enabled)
The plugin configuration includes:
- Server path and Java home
- Admin credentials (admin/admin)
- Ports: HTTP(8080), HTTPS(8181), Admin(4848)
- Development features enabled
- Debug port: 9009

## Usage Recommendations

### For Development with Payara Server
1. Use **Cargo plugin** for reliable deployment: `mvn cargo:redeploy`
2. Start server: `mvn cargo:start`
3. Stop server: `mvn cargo:stop`

### For Development with Tomcat
1. Use **Tomcat plugin** for quick testing: `mvn tomcat7:run`
2. Deploy to external Tomcat: `mvn tomcat7:deploy`

### For Production
1. Build WAR: `mvn clean package`
2. Deploy manually via Payara Admin Console or asadmin
3. Or deploy to Tomcat via manager interface

### Future: Official Plugin
When available, use: `mvn payara-server:dev` for the best development experience.

## Troubleshooting

### Cargo Plugin Issues
- Ensure Payara Server is installed at: `D:/devtools/payara5`
- Check that domain1 exists and admin user is configured
- Verify ports 4848 and 8080 are available
- Make sure Payara server is stopped before using `mvn cargo:start`

### Tomcat Plugin Issues
- Verify Tomcat manager is deployed and accessible
- Check credentials in Maven settings.xml for `tomcat-local` server
- Ensure Tomcat is running when using deploy/undeploy commands
- Verify manager URL is accessible: http://localhost:8080/manager/text

### Official Payara Plugin Issues
- Check if you have Payara Enterprise access
- Verify plugin is available in configured repositories
- Uncomment plugin configuration in pom.xml

## Configuration Files

### Maven Settings (settings.xml)
For Tomcat deployment, ensure you have server configuration:
```xml
<servers>
    <server>
        <id>tomcat-local</id>
        <username>admin</username>
        <password>admin</password>
    </server>
</servers>
```

### Current Properties
```xml
<payara.home>D:/devtools/payara5</payara.home>
<payara.domainName>domain1</payara.domainName>
<context.root>segundoEjemplo</context.root>
<payara.java.home>D:/devtools/jdk17.0.17_10</payara.java.home>
<payara.debug.port>9009</payara.debug.port>
<payara.debug.enabled>true</payara.debug.enabled>
```

## Links
- [Payara Server Maven Plugin Documentation](https://docs.payara.fish/enterprise/docs/Technical%20Documentation/Ecosystem/Project%20Management%20Tools/Maven%20Plugin/Payara%20Server%20Maven%20Plugin.html)
- [Cargo Plugin Documentation](https://codehaus-cargo.github.io/cargo/Maven+plugin.html)
- [Tomcat Maven Plugin Documentation](https://tomcat.apache.org/maven-plugin.html)