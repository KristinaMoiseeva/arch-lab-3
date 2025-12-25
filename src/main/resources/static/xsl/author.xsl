<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8"/>

    <xsl:template match="/">
        <html>
            <head><title>Author</title></head>
            <body>
                <p>
                    <a href="/api/authors?format=xml">← Authors</a> |
                    <a href="/api/books?format=xml">Books</a>
                </p>

                <h1>Author</h1>
                <ul>
                    <li><b>ID:</b> <xsl:value-of select="author/id"/></li>
                    <li><b>Name:</b> <xsl:value-of select="author/name"/></li>
                    <li><b>Email:</b> <xsl:value-of select="author/email"/></li>
                </ul>

                <h2>Books by this author</h2>
                <table border="1" cellpadding="6">
                    <tr><th>ID</th><th>Title</th><th>ISBN</th><th>Year</th></tr>
                    <xsl:for-each select="author/books/book">
                        <tr>
                            <td><a href="/api/books/{id}?format=xml"><xsl:value-of select="id"/></a></td>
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
