<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8"/>

    <xsl:template match="/">
        <html>
            <head><title>Books</title></head>
            <body>
                <h1>Books</h1>
                <p>
                    <a href="/api/books?format=xml">Books (XML)</a> |
                    <a href="/api/authors?format=xml">Authors (XML)</a>
                </p>

                <table border="1" cellpadding="6">
                    <tr><th>ID</th><th>Author</th><th>Title</th><th>ISBN</th><th>Year</th></tr>
                    <xsl:for-each select="books/book">
                        <tr>
                            <td><a href="/api/books/{id}?format=xml"><xsl:value-of select="id"/></a></td>
                            <td><a href="/api/authors/{authorId}?format=xml"><xsl:value-of select="authorId"/></a></td>
                            <td><xsl:value-of select="title"/></td>
                            <td><xsl:value-of select="isbn"/></td>
                            <td><xsl:value-of select="publishedYear"/></td>
                        </tr>
                    </xsl:for-each>
                </table>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
