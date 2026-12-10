
<h1 align="center">Mandrel</h1>

<p align="center">
    Gradle tooling for the KOIL team.
</p>

<h2>Features</h2>

<h3>DocIndex</h3>

<p>
    DocIndex analyses project source code and generates a structured
    documentation index, providing an overview of the project's
    architecture, systems, dependencies and implementation.
</p>

<h4>Documentation</h4>

<ul>
    <li>Project overview</li>
    <li>Architecture</li>
    <li>Systems</li>
    <li>Dependencies</li>
    <li>Execution flows</li>
    <li>Source maps</li>
    <li>Configurations</li>
    <li>Commands</li>
    <li>Mixins</li>
    <li>Screens</li>
    <li>Registries</li>
</ul>

<h4>JSON Outputs</h4>

<ul>
    <li><code>symbols.json</code></li>
    <li><code>classes.json</code></li>
    <li><code>packages.json</code></li>
    <li><code>systems.json</code></li>
    <li><code>dependencies.json</code></li>
    <li><code>callgraph.json</code></li>
    <li><code>configs.json</code></li>
    <li><code>metadata.json</code></li>
</ul>

<h4>Tasks</h4>

<table>
    <thead>
    <tr>
        <th>Task</th>
        <th>Description</th>
    </tr>
    </thead>
    <tbody>
    <tr>
        <td><code>docIndex</code></td>
        <td>Analyses the project and generates its documentation index.</td>
    </tr>
    <tr>
        <td><code>docIndexValidate</code></td>
        <td>Validates the generated documentation index.</td>
    </tr>
    </tbody>
</table>

<p>
    All Mandrel tasks are registered under the
    <code>mandrel</code> Gradle task group.
</p>

<h2>Usage</h2>

<p>Add to your project:</p>

<pre><code>plugins {
    id 'net.mandrel' version '1.0.0'
}</code></pre>

<p>Generate the documentation index:</p>

<pre><code>./gradlew docIndex</code></pre>

<p>Validate the generated index:</p>

<pre><code>./gradlew docIndexValidate</code></pre>
