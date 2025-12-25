<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8"/>

    <xsl:template match="/">
        <html>
            <head><title>Authors</title></head>
            <body>
                <h1>Authors</h1>
                <p>
                    <a href="/api/authors?format=xml">Authors (XML)</a> |
                    <a href="/api/books?format=xml">Books (XML)</a>
                </p>

                <table border="1" cellpadding="6">
                    <tr><th>ID</th><th>Name</th><th>Email</th></tr>
                    <xsl:for-each select="authors/author">
                        <tr>
                            <td><a href="/api/authors/{id}?format=xml"><xsl:value-of select="id"/></a></td>
                            <td><xsl:value-of select="name"/></td>
                            <td><xsl:value-of select="email"/></td>
                        </tr>
                    </xsl:for-each>
                </table>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
