# API Test Framework

Framework completo para testes de API com RestAssured, incluindo captura automática de evidências e monitoramento de performance.

## 🚀 Características

- ✅ Suporte a todos os métodos HTTP (GET, POST, PUT, DELETE, PATCH, etc.)
- 🔐 Múltiplos tipos de autenticação (Basic, Bearer Token, API Key, OAuth2)
- 📸 Captura automática de evidências (request/response)
- ⚡ Monitoramento de performance com métricas detalhadas
- 📊 Geração de relatórios HTML, JSON e CSV
- 🎯 Validação de SLA e detecção de anomalias
- 🔒 Mascaramento automático de dados sensíveis
- 📈 Cálculo de percentis (P95, P99) e throughput

## 📦 Instalação

bash git clone cd api-test-framework mvn clean install

## 🎯 Uso Básico

<div class="widget code-container remove-before-copy"><div class="code-header non-draggable"><span class="iaf s13 w700 code-language-placeholder">java</span><div class="code-copy-button"><span class="iaf s13 w500 code-copy-placeholder">Copiar</span><img class="code-copy-icon" src="data:image/svg+xml;utf8,%0A%3Csvg%20xmlns%3D%22http%3A%2F%2Fwww.w3.org%2F2000%2Fsvg%22%20width%3D%2216%22%20height%3D%2216%22%20viewBox%3D%220%200%2016%2016%22%20fill%3D%22none%22%3E%0A%20%20%3Cpath%20d%3D%22M10.8%208.63V11.57C10.8%2014.02%209.82%2015%207.37%2015H4.43C1.98%2015%201%2014.02%201%2011.57V8.63C1%206.18%201.98%205.2%204.43%205.2H7.37C9.82%205.2%2010.8%206.18%2010.8%208.63Z%22%20stroke%3D%22%23717C92%22%20stroke-width%3D%221.05%22%20stroke-linecap%3D%22round%22%20stroke-linejoin%3D%22round%22%2F%3E%0A%20%20%3Cpath%20d%3D%22M15%204.42999V7.36999C15%209.81999%2014.02%2010.8%2011.57%2010.8H10.8V8.62999C10.8%206.17999%209.81995%205.19999%207.36995%205.19999H5.19995V4.42999C5.19995%201.97999%206.17995%200.999992%208.62995%200.999992H11.57C14.02%200.999992%2015%201.97999%2015%204.42999Z%22%20stroke%3D%22%23717C92%22%20stroke-width%3D%221.05%22%20stroke-linecap%3D%22round%22%20stroke-linejoin%3D%22round%22%2F%3E%0A%3C%2Fsvg%3E%0A" /></div></div><pre id="code-d7h8p8s5y" style="color:white;font-family:Consolas, Monaco, &quot;Andale Mono&quot;, &quot;Ubuntu Mono&quot;, monospace;text-align:left;white-space:pre;word-spacing:normal;word-break:normal;word-wrap:normal;line-height:1.5;font-size:1em;-moz-tab-size:4;-o-tab-size:4;tab-size:4;-webkit-hyphens:none;-moz-hyphens:none;-ms-hyphens:none;hyphens:none;padding:8px;margin:8px;overflow:auto;background:#011627;width:calc(100% - 8px);border-radius:8px;box-shadow:0px 8px 18px 0px rgba(120, 120, 143, 0.10), 2px 2px 10px 0px rgba(255, 255, 255, 0.30) inset"><code class="language-java" style="white-space:pre;color:#d6deeb;font-family:Consolas, Monaco, &quot;Andale Mono&quot;, &quot;Ubuntu Mono&quot;, monospace;text-align:left;word-spacing:normal;word-break:normal;word-wrap:normal;line-height:1.5;font-size:1em;-moz-tab-size:4;-o-tab-size:4;tab-size:4;-webkit-hyphens:none;-moz-hyphens:none;-ms-hyphens:none;hyphens:none"><span class="token" style="color:rgb(99, 119, 119);font-style:italic">// Configuração simples</span><span>
</span><span></span><span class="token" style="color:rgb(255, 203, 139)">ApiTestConfig</span><span> config </span><span class="token" style="color:rgb(127, 219, 202)">=</span><span> </span><span class="token" style="color:rgb(255, 203, 139)">ApiTestConfig</span><span class="token" style="color:rgb(199, 146, 234)">.</span><span class="token" style="color:rgb(130, 170, 255)">builder</span><span class="token" style="color:rgb(199, 146, 234)">(</span><span class="token" style="color:rgb(199, 146, 234)">)</span><span>
</span><span>    </span><span class="token" style="color:rgb(199, 146, 234)">.</span><span class="token" style="color:rgb(130, 170, 255)">baseUrl</span><span class="token" style="color:rgb(199, 146, 234)">(</span><span class="token" style="color:rgb(173, 219, 103)">&quot;https://api.exemplo.com&quot;</span><span class="token" style="color:rgb(199, 146, 234)">)</span><span>
</span><span>    </span><span class="token" style="color:rgb(199, 146, 234)">.</span><span class="token" style="color:rgb(130, 170, 255)">endpoint</span><span class="token" style="color:rgb(199, 146, 234)">(</span><span class="token" style="color:rgb(173, 219, 103)">&quot;/users&quot;</span><span class="token" style="color:rgb(199, 146, 234)">)</span><span>
</span><span>    </span><span class="token" style="color:rgb(199, 146, 234)">.</span><span class="token" style="color:rgb(130, 170, 255)">method</span><span class="token" style="color:rgb(199, 146, 234)">(</span><span class="token" style="color:rgb(173, 219, 103)">&quot;GET&quot;</span><span class="token" style="color:rgb(199, 146, 234)">)</span><span>
</span><span>    </span><span class="token" style="color:rgb(199, 146, 234)">.</span><span class="token" style="color:rgb(130, 170, 255)">captureEvidence</span><span class="token" style="color:rgb(199, 146, 234)">(</span><span class="token" style="color:rgb(255, 88, 116)">true</span><span class="token" style="color:rgb(199, 146, 234)">)</span><span>
</span><span>    </span><span class="token" style="color:rgb(199, 146, 234)">.</span><span class="token" style="color:rgb(130, 170, 255)">monitorPerformance</span><span class="token" style="color:rgb(199, 146, 234)">(</span><span class="token" style="color:rgb(255, 88, 116)">true</span><span class="token" style="color:rgb(199, 146, 234)">)</span><span>
</span><span>    </span><span class="token" style="color:rgb(199, 146, 234)">.</span><span class="token" style="color:rgb(130, 170, 255)">build</span><span class="token" style="color:rgb(199, 146, 234)">(</span><span class="token" style="color:rgb(199, 146, 234)">)</span><span class="token" style="color:rgb(199, 146, 234)">;</span><span>
</span>
<span></span><span class="token" style="color:rgb(99, 119, 119);font-style:italic">// Execução</span><span>
</span><span></span><span class="token" style="color:rgb(255, 203, 139)">ApiTestExecutor</span><span> executor </span><span class="token" style="color:rgb(127, 219, 202)">=</span><span> </span><span class="token" style="color:rgb(127, 219, 202)">new</span><span> </span><span class="token" style="color:rgb(255, 203, 139)">ApiTestExecutor</span><span class="token" style="color:rgb(199, 146, 234)">(</span><span>config</span><span class="token" style="color:rgb(199, 146, 234)">)</span><span class="token" style="color:rgb(199, 146, 234)">;</span><span>
</span><span></span><span class="token" style="color:rgb(255, 203, 139)">Response</span><span> response </span><span class="token" style="color:rgb(127, 219, 202)">=</span><span> executor</span><span class="token" style="color:rgb(199, 146, 234)">.</span><span class="token" style="color:rgb(130, 170, 255)">executeSingleRequest</span><span class="token" style="color:rgb(199, 146, 234)">(</span><span class="token" style="color:rgb(199, 146, 234)">)</span><span class="token" style="color:rgb(199, 146, 234)">;</span><span>
</span></code></pre></div>

## 📚 Exemplos

Veja a pasta `src/test/java/com/eduardograngeiro/apitest/examples/` para exemplos completos de uso.

## 📄 Relatórios

Os relatórios são gerados automaticamente em:
- `target/evidence-reports/` - Relatórios de evidências
- `target/performance-reports/` - Relatórios de performance
- `target/consolidated-reports/` - Relatórios consolidados

## 👨‍💻 Autor

Eduardo Grangeiro

## 📝 Licença

MIT License