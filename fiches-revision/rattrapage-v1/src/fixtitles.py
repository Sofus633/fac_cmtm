import re,sys
for p in sys.argv[1:]:
    s=open(p).read()
    def rep(m):
        cmd,title=m.group(1),m.group(2)
        if '$' not in title or 'texorpdfstring' in title: return m.group(0)
        def conv(t):
            for a,b in [('\\equiv','≡'),('\\pmod','mod'),('\\lambda','λ'),('\\mapsto','↦'),('\\le','≤'),('\\times','×'),('\\mathbb',''),('\\mathcal',''),('\\ll','≪'),('\\sim','∼'),('\\in','∈')]:
                t=t.replace(a,b)
            t=re.sub(r'\^\{([^}]*)\}',r'^\1',t)
            return re.sub(r'\\[a-zA-Z]+|[{}_\\]','',t)
        plain=re.sub(r'\$([^$]*)\$', lambda k: conv(k.group(1)), title)
        plain=re.sub(r'\s+',' ',plain).strip()
        return '\\%s{\\texorpdfstring{%s}{%s}}'%(cmd,title,plain)
    s=re.sub(r'\\(section|subsection|subsubsection)\{((?:[^{}]|\{[^{}]*\})*)\}',rep,s)
    open(p,'w').write(s)
